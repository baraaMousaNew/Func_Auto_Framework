package driver.browser_options.selenium.lambda;

import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;
import driver.enums.WebBrowsersEnum;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;
import java.util.List;

public class SeleniumFirefoxLambdaOptions implements BrowserOptions<DesiredCapabilities, DesiredCapabilities> {

    @Override
    public DesiredCapabilities getBrowserOptions() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability("browserName", WebBrowsersEnum.FIREFOX.label);
        desiredCapabilities.setCapability("browserVersion", Platform.PlatformProperties.cbtBrowserVersion);
        desiredCapabilities.setCapability("platformName", Platform.PlatformProperties.cbtPlatform); // If this cap isn't specified, it will just get any available one.
//        desiredCapabilities.setCapability("build", "LambdaTestSampleApp");
//        desiredCapabilities.setCapability("name", "Selenium Test");
        return desiredCapabilities;
    }

    @Override
    public DesiredCapabilities arguments(DesiredCapabilities desiredCapabilities) {
        return desiredCapabilities;
    }
}
