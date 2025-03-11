package driver.products.chrome_product;

import driver.browser_options.BrowserOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumChrome implements Chrome<ChromeDriver, ChromeOptions>{

    @Override
    public ChromeDriver createInstance(BrowserOptions<ChromeOptions> browserOptions) {
        return new ChromeDriver(browserOptions.getBrowserOptions());
    }
}
