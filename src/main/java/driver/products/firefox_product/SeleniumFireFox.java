package driver.products.firefox_product;

import driver.browser_options.BrowserOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class SeleniumFireFox implements Firefox<FirefoxDriver, FirefoxOptions>{

    @Override
    public FirefoxDriver createInstance(BrowserOptions<FirefoxOptions> browserOptions) {
        return new FirefoxDriver(browserOptions.getBrowserOptions());
    }
}
