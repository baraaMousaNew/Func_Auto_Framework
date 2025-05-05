package driver.products.firefox_product;

import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;

public class SeleniumFireFox implements Firefox<FirefoxDriver, FirefoxOptions, RemoteWebDriver, FirefoxOptions, List<String>, DesiredCapabilities> {

    @Override
    public FirefoxDriver createLocalInstance(BrowserOptions<FirefoxOptions, List<String>> browserOptions) {
        return new FirefoxDriver(browserOptions.getBrowserOptions());
    }

    @Override
    public RemoteWebDriver createDockerInstance(BrowserOptions<FirefoxOptions, List<String>> browserOptions) {
        URL url;
        try{
            url = new URL(Platform.PlatformProperties.remoteDriverUrl);
        }catch (MalformedURLException e){
            throw new RuntimeException("Error handling the url " + Platform.PlatformProperties.remoteDriverUrl);
        }
        return new RemoteWebDriver(url, browserOptions.getBrowserOptions());
    }

    @Override
    public RemoteWebDriver createLambdaInstance(BrowserOptions<DesiredCapabilities, DesiredCapabilities> browserOptions) {
        RemoteWebDriver remoteWebDriver;
        try{
            remoteWebDriver = new RemoteWebDriver(new URL("https://" + Platform.PlatformProperties.lambdaUsername
                    + ":" + Platform.PlatformProperties.lambdaAccessKey
                    + Platform.PlatformProperties.lambdaGrid), browserOptions.getBrowserOptions());
        }catch (MalformedURLException e){
            throw new RuntimeException("Error creating URL for lambda test: " + e);
        }
        return remoteWebDriver;
    }


}
