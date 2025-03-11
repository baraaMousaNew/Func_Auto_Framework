package driver.products.firefox_product;

import com.microsoft.playwright.*;
import driver.browser_options.BrowserOptions;

public class PlaywrightFireFox implements Firefox<BrowserContext, BrowserType.LaunchOptions> {

    private final Playwright playwright;

    public PlaywrightFireFox(Playwright playwright) {
        this.playwright = playwright;
    }

    @Override
    public BrowserContext createInstance(BrowserOptions<BrowserType.LaunchOptions> browserOptions) {
        Browser browser = playwright.firefox().launch(browserOptions.getBrowserOptions());
        return browser.newContext();
    }
}
