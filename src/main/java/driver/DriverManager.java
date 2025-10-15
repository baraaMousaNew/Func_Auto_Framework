package driver;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import config_resources.config.Platform;
import driver.browser_options.playwright.PlaywrightChromeOptions;
import driver.browser_options.playwright.PlaywrightDockerOptions;
import driver.browser_options.playwright.PlaywrightFirefoxOptions;
import driver.browser_options.playwright.lambda.PlaywrightChromeLambdaOptions;
import driver.browser_options.playwright.lambda.PlaywrightFirefoxLambdaOptions;
import driver.enums.RemoteEnvironmentsEnum;
import driver.enums.WebBrowsersEnum;
import driver.factories.PlaywrightWebDriverFactory;
import org.assertj.core.api.SoftAssertions;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DriverManager {

    private static ThreadLocal<DriverCollection> drivers = new ThreadLocal<>();

    public synchronized static void setDriver(){
        String browser = Platform.PlatformProperties.browser;
        boolean remote = Platform.PlatformProperties.remote;
        DriverCollection driverCollection = new DriverCollection();
            if (browser.equalsIgnoreCase(WebBrowsersEnum.CHROME.label)) {
                if(remote){
                    if(Objects.equals(Platform.PlatformProperties.remoteEnvironment, RemoteEnvironmentsEnum.LAMBDA.label)){
                        driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createLambdaInstance(new PlaywrightChromeLambdaOptions()));
                    }else{
                        driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createDockerInstance(new PlaywrightDockerOptions()));
                    }
                }else{
                    driverCollection.setContext(new PlaywrightWebDriverFactory().createChrome().createLocalInstance(new PlaywrightChromeOptions()));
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
            drivers.set(driverCollection);
    }

    public static void killDriver(){
            drivers.get().getContext().close();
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

    public static void setPage(Page page) {
        drivers.get().setPage(page);
    }

}
