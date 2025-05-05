package listener;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.TestTool;
import driver.enums.AutomationToolsEnum;
import driver.enums.WebBrowsersEnum;
import io.qameta.allure.Allure;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.*;
import report.ReportCustomContext;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class TestListener implements ITestListener, ISuiteListener {

//    public static final AutomationToolsEnum tool = getTool();

    private static AutomationToolsEnum getTool(ITestResult result){
        TestTool tool = null;
        AutomationToolsEnum automationTool = null;
        try{
            tool = result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(TestTool.class);
        }catch (Exception e){
            throw new RuntimeException("Error extracting the TestTool Tag from Test Method: " + e);
        }
        if(Objects.isNull(tool)){
            automationTool = AutomationToolsEnum.valueOfLabel(Platform.PlatformProperties.tool);
        }else{
            automationTool = tool.name();
        }
        return automationTool;
    }

    @Override
    public void onStart(ISuite suite) {
        boolean remote = Platform.PlatformProperties.remote;
        List<String> remoteBrowsers = Platform.PlatformProperties.remoteBrowsers;
        List<String> localBrowsers = Platform.PlatformProperties.localBrowsers;
        String selectedBrowser = Platform.PlatformProperties.browser;
        if(remote){
            if(!remoteBrowsers.contains(selectedBrowser)){
                throw new UnsupportedOperationException("Remote browsers list doesn't support the selected browser: " + selectedBrowser);
            }
        } else {
            if(!localBrowsers.contains(selectedBrowser)){
                throw new UnsupportedOperationException("Local browsers list doesn't support the selected browser: " + selectedBrowser);
            }
        }
        if(Platform.PlatformProperties.captureTraffic &&
                !Platform.PlatformProperties.browser.equalsIgnoreCase(WebBrowsersEnum.CHROME.label)
        && !Platform.PlatformProperties.remote){
            throw new UnsupportedOperationException("Capture Traffic can only work with chrome driver and for local runs");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ITestListener.super.onFinish(context);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        AutomationToolsEnum tool = getTool(result);
        DriverManager.killDriver(tool);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        AutomationToolsEnum tool = getTool(result);
        DriverManager.killDriver(tool);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        byte [] screenshot = new ReportCustomContext().getReportCustom().takeFullPageScreenshot();
        Allure.addAttachment("Test Failure Screenshot", new ByteArrayInputStream(screenshot));
//        ITestListener.super.onTestFailure(result);
        AutomationToolsEnum tool = getTool(result);
        DriverManager.killDriver(tool);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        AutomationToolsEnum tool = getTool(result);
        DriverManager.logRequests(result.getTestClass().getName()+ "_" +
                result.getMethod().getMethodName());
        DriverManager.killDriver(tool);
    }

    @Override
    public void onTestStart(ITestResult result) {
        if(Platform.PlatformProperties.changeDriven){
            if(skipOrRun(result.getTestClass().getName()+ "_" +
                    result.getMethod().getMethodName())){
                AutomationToolsEnum tool = getTool(result);
                DriverManager.setDriver(tool);
            }else {
                throw new SkipException("Test case is skipped due to change driven");
            }
        }else {
            AutomationToolsEnum tool = getTool(result);
            DriverManager.setDriver(tool);
        }

    }

    @Override
    public void onFinish(ISuite suite) {
        ISuiteListener.super.onFinish(suite);
    }

    private boolean skipOrRun(String testCase){
        FileReader fileReader;
        JSONObject testJSONObject;
        JSONObject impactedJSONObject;
        JSONParser parser = new JSONParser();
        try{
            fileReader = new FileReader("src/test/resources/apis/" + testCase + ".json");
            Object testObject = parser.parse(fileReader);
            testJSONObject = (JSONObject) testObject;
        }catch (IOException | ParseException e) {
            throw new RuntimeException("Error loading apis file of test case: " + testCase + ".\nError: " + e);
        }
        try{
            fileReader = new FileReader("src/test/resources/impacted_area/impacted_apis.json");
            Object impactedObject = parser.parse(fileReader);
            impactedJSONObject = (JSONObject) impactedObject;
        }catch (IOException| ParseException e){
            throw new RuntimeException("Error loading file of impacted apis. \nError: " + e);
        }
        JSONArray caseApis = (JSONArray) testJSONObject.get("Requests");
        JSONArray impactedApis = ((JSONArray)impactedJSONObject.get("Requests"));
        for (Object impactedApi : impactedApis) {
            if (caseApis.contains(impactedApi)) {
                return true;
            }
        }
        return false;
    }
}
