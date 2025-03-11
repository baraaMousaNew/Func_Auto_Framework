package driver;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import config_resources.config.Platform;
import driver.browser_options.playwright.PlaywrightChromeOptions;
import driver.browser_options.playwright.PlaywrightFirefoxOptions;
import driver.browser_options.selenium.SeleniumChromeOptions;
import driver.browser_options.selenium.SeleniumFirefoxOptions;
import driver.enums.AutomationToolsEnum;
import driver.enums.WebBrowsersEnum;
import driver.factories.PlaywrightWebDriverFactory;
import driver.factories.SeleniumWebDriverFactory;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    private static ThreadLocal<DriverCollection> drivers = new ThreadLocal<>();

    public synchronized static void setDriver(AutomationToolsEnum tool){
        //String tool = Platform.PlatformProperties.tool;
        String browser = Platform.PlatformProperties.browser;
        if(tool == AutomationToolsEnum.SELENIUM) {
            if (browser.equalsIgnoreCase(WebBrowsersEnum.CHROME.label)) {
                DriverCollection driverCollection = new DriverCollection();
                driverCollection.setWebDriver(new SeleniumWebDriverFactory().createChrome().createInstance(new SeleniumChromeOptions()));
                driverCollection.setSoftAssertions(new SoftAssertions());
                driverCollection.setThreadVariables(new HashMap<>());
                drivers.set(driverCollection);
            } else if (browser.equalsIgnoreCase(WebBrowsersEnum.FIREFOX.label)) {
                DriverCollection driverCollection = new DriverCollection();
                driverCollection.setWebDriver(new SeleniumWebDriverFactory().createFirefox().createInstance(new SeleniumFirefoxOptions()));
                driverCollection.setSoftAssertions(new SoftAssertions());
                driverCollection.setThreadVariables(new HashMap<>());
                drivers.set(driverCollection);
            } else {
                throw new RuntimeException("The browser " + browser + " is not supported");
            }
        } else if (tool == AutomationToolsEnum.PLAYWRIGHT) {
            if (browser.equalsIgnoreCase(WebBrowsersEnum.CHROME.label)) {
                DriverCollection driverCollection = new DriverCollection();
                driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createInstance(new PlaywrightChromeOptions()));
                driverCollection.setPage(driverCollection.getContext().newPage());
                driverCollection.setSoftAssertions(new SoftAssertions());
                driverCollection.setThreadVariables(new HashMap<>());
                drivers.set(driverCollection);
            } else if (browser.equalsIgnoreCase(WebBrowsersEnum.FIREFOX.label)) {
                DriverCollection driverCollection = new DriverCollection();
                driverCollection.setContext(new PlaywrightWebDriverFactory().createFirefox().createInstance(new PlaywrightFirefoxOptions()));
                driverCollection.setPage(driverCollection.getContext().newPage());
                driverCollection.setSoftAssertions(new SoftAssertions());
                driverCollection.setThreadVariables(new HashMap<>());
                drivers.set(driverCollection);
            } else {
                throw new RuntimeException("The browser " + browser + " is not supported");
            }
        } else {
            throw new RuntimeException("Unsupported tool: " + tool.toString());
        }
    }

    public static WebDriver getDriver(){
        return drivers.get().getWebDriver();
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

    public static void setPage(Page page){
        drivers.get().setPage(page);
    }
}
