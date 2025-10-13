package driver;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import config_resources.config.Platform;
import driver.browser_options.playwright.PlaywrightChromeOptions;
import driver.browser_options.playwright.PlaywrightDockerOptions;
import driver.browser_options.playwright.PlaywrightFirefoxOptions;
import driver.browser_options.playwright.lambda.PlaywrightChromeLambdaOptions;
import driver.browser_options.playwright.lambda.PlaywrightFirefoxLambdaOptions;
import driver.browser_options.selenium.SeleniumChromeOptions;
import driver.browser_options.selenium.SeleniumFirefoxOptions;
import driver.browser_options.selenium.lambda.SeleniumChromeLambdaOptions;
import driver.browser_options.selenium.lambda.SeleniumFirefoxLambdaOptions;
import driver.enums.AutomationToolsEnum;
import driver.enums.RemoteEnvironmentsEnum;
import driver.enums.WebBrowsersEnum;
import driver.factories.api.RestAssuredFactory;
import driver.factories.web.PlaywrightWebDriverFactory;
import driver.factories.web.SeleniumWebDriverFactory;
import driver.traffic.PlaywrightCaptureTraffic;
import driver.traffic.SeleniumCaptureTraffic;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.SoftAssertions;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DriverManager {

    private static ThreadLocal<DriverCollection> drivers = new ThreadLocal<>();

    public synchronized static void setDriver(AutomationToolsEnum tool){
        //String tool = Platform.PlatformProperties.tool;
        String browser = Platform.PlatformProperties.browser;
        boolean remote = Platform.PlatformProperties.remote;
        DriverCollection driverCollection = new DriverCollection();
        if(tool == AutomationToolsEnum.SELENIUM) {
            if (browser.equalsIgnoreCase(WebBrowsersEnum.CHROME.label)) {
                    if(remote){
                        if(Objects.equals(Platform.PlatformProperties.remoteEnvironment, RemoteEnvironmentsEnum.LAMBDA.label)){
                            driverCollection.setWebDriver(new SeleniumWebDriverFactory().createChrome().createLambdaInstance(new SeleniumChromeLambdaOptions()));
                        }else{
                            driverCollection.setWebDriver(new SeleniumWebDriverFactory().createChrome().createDockerInstance(new SeleniumChromeOptions()));
                        }
                    }else {
                        ChromeDriver driver = new SeleniumWebDriverFactory().createChrome().createLocalInstance(new SeleniumChromeOptions());
                        driverCollection.setWebDriver(driver);
                        if(Platform.PlatformProperties.captureTraffic){
                            driverCollection.setApis(new ArrayList<>());
                            new SeleniumCaptureTraffic().capture(driver, driverCollection.getApis());
                        }
                    }
            } else if (browser.equalsIgnoreCase(WebBrowsersEnum.FIREFOX.label)) {
                if(remote){
                    if(Objects.equals(Platform.PlatformProperties.remoteEnvironment, RemoteEnvironmentsEnum.LAMBDA.label)){
                        driverCollection.setWebDriver(new SeleniumWebDriverFactory().createFirefox().createLambdaInstance(new SeleniumFirefoxLambdaOptions()));
                    }else{
                        driverCollection.setWebDriver(new SeleniumWebDriverFactory().createFirefox().createDockerInstance(new SeleniumFirefoxOptions()));
                    }
                }else{
                    driverCollection.setWebDriver(new SeleniumWebDriverFactory().createFirefox().createLocalInstance(new SeleniumFirefoxOptions()));
                }
            } else {
                    throw new RuntimeException("The browser " + browser + " is not implemented");
            }
            driverCollection.setSoftAssertions(new SoftAssertions());
            driverCollection.setThreadVariables(new HashMap<>());
            driverCollection.setTool(AutomationToolsEnum.SELENIUM);
            drivers.set(driverCollection);
        } else if (tool == AutomationToolsEnum.PLAYWRIGHT) {
            if (browser.equalsIgnoreCase(WebBrowsersEnum.CHROME.label)) {
                if(remote){
                    if(Objects.equals(Platform.PlatformProperties.remoteEnvironment, RemoteEnvironmentsEnum.LAMBDA.label)){
                        driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createLambdaInstance(new PlaywrightChromeLambdaOptions()));
                    }else{
                        driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createDockerInstance(new PlaywrightDockerOptions()));
                    }
                }else{
                    driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createLocalInstance(new PlaywrightChromeOptions()));
                    if(Platform.PlatformProperties.captureTraffic){
                        driverCollection.setApis(new ArrayList<>());
                        new PlaywrightCaptureTraffic().capture(driverCollection.getContext(), driverCollection.getApis());
                    }
                }
            } else if (browser.equalsIgnoreCase(WebBrowsersEnum.FIREFOX.label)) {
                if(remote){
                    if(Objects.equals(Platform.PlatformProperties.remoteEnvironment, RemoteEnvironmentsEnum.LAMBDA.label)){
                        driverCollection.setContext(new PlaywrightWebDriverFactory().createFirefox().createLambdaInstance(new PlaywrightFirefoxLambdaOptions()));
                    }else{
                        driverCollection.setContext(new PlaywrightWebDriverFactory().createFirefox().createDockerInstance(new PlaywrightDockerOptions()));
                    }
                }else {
                    driverCollection.setContext(new PlaywrightWebDriverFactory().createFirefox().createLocalInstance(new PlaywrightFirefoxOptions()));
                }
            } else {
                throw new RuntimeException("The browser " + browser + " is not implemented");
            }
            driverCollection.setPage(driverCollection.getContext().newPage());
            driverCollection.setSoftAssertions(new SoftAssertions());
            driverCollection.setThreadVariables(new HashMap<>());
            driverCollection.setTool(AutomationToolsEnum.PLAYWRIGHT);
            drivers.set(driverCollection);
        } else if (tool == AutomationToolsEnum.REST_ASSURED) {
            driverCollection.setRequestSpecification(new RestAssuredFactory().createRestAssured().initiate());
            driverCollection.setTool(AutomationToolsEnum.REST_ASSURED);
            drivers.set(driverCollection);
        } else {
            throw new RuntimeException("Unsupported tool: " + tool.toString());
        }
    }

    public static WebDriver getDriver(){
        return drivers.get().getWebDriver();
    }

    public static void killDriver(AutomationToolsEnum tool){
        if(Objects.equals(tool, AutomationToolsEnum.SELENIUM)){
            drivers.get().getWebDriver().quit();
        } else if (Objects.equals(tool, AutomationToolsEnum.PLAYWRIGHT)) {
            drivers.get().getContext().close();
        }
    }

    public static void logRequests(String testCase){
        if(Platform.PlatformProperties.captureTraffic){
            try {
                FileWriter fileWriter = new FileWriter("src/test/resources/apis/" + testCase + ".json");
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("Requests", DriverManager.getApis());
                fileWriter.write(jsonObject.toJSONString());
                fileWriter.close();
            }catch (IOException e){
                throw new RuntimeException("Error filling recorded API calls to file of test case: " + testCase);
            }
        }
    }

    public static SoftAssertions getSoftAssertion(){
        return drivers.get().getSoftAssertions();
    }

    public static Map<String, String> getThreadVariables(){
        return drivers.get().getThreadVariables();
    }

    public static BrowserContext getContext(){
        return drivers.get().getContext();
    }

    public static Page getPage(){
        return drivers.get().getPage();
    }

    public static AutomationToolsEnum getTool(){
        return drivers.get().getTool();
    }

    public static ArrayList<String> getApis(){
        return drivers.get().getApis();
    }

    public static void setPage(Page page) {
        drivers.get().setPage(page);
    }

    public static RequestSpecification getRestAssured(){
        return drivers.get().getRequestSpecification();
    }

}
