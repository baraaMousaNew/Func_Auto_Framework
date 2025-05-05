package driver.products.chrome_product;

import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SeleniumChrome implements Chrome<ChromeDriver, ChromeOptions, RemoteWebDriver,ChromeOptions, List<String>, DesiredCapabilities>{

    @Override
    public ChromeDriver createLocalInstance(BrowserOptions<ChromeOptions, List<String>> browserOptions) {
        return new ChromeDriver(browserOptions.getBrowserOptions());
    }

    @Override
    public RemoteWebDriver createDockerInstance(BrowserOptions<ChromeOptions, List<String>> browserOptions) {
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
