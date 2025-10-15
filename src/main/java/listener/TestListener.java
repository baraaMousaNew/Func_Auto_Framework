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
        DriverManager.killDriver();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        DriverManager.killDriver();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        byte [] screenshot = new ReportCustomContext().getReportCustom().takeFullPageScreenshot();
        Allure.addAttachment("Test Failure Screenshot", new ByteArrayInputStream(screenshot));
        DriverManager.killDriver();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        DriverManager.killDriver();
    }

    @Override
    public void onTestStart(ITestResult result) {
        DriverManager.setDriver();
    }

    @Override
    public void onFinish(ISuite suite) {
        ISuiteListener.super.onFinish(suite);
    }
}
