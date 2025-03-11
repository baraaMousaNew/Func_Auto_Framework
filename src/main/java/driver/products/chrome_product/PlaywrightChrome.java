package driver.products.chrome_product;

import com.microsoft.playwright.*;
import driver.browser_options.BrowserOptions;

public class PlaywrightChrome implements Chrome<BrowserContext, BrowserType.LaunchOptions>{

    private final Playwright playwright;

    public PlaywrightChrome(Playwright playwright) {
        this.playwright = playwright;
    }

    @Override
    public BrowserContext createInstance(BrowserOptions<BrowserType.LaunchOptions> browserOptions) {
        Browser browser = playwright.chromium().launch(browserOptions.getBrowserOptions());
        return browser.newContext();
    }
}
