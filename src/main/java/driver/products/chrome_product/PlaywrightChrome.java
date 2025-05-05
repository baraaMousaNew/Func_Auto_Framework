package driver.products.chrome_product;

import com.google.gson.JsonObject;
import com.microsoft.playwright.*;
import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlaywrightChrome implements Chrome<BrowserContext, BrowserType.LaunchOptions, BrowserContext, BrowserType.ConnectOptions, List<String>, JsonObject> {

    private final Playwright playwright;

    public PlaywrightChrome() {
        this.playwright = Playwright.create();
    }

    @Override
    public BrowserContext createLocalInstance(BrowserOptions<BrowserType.LaunchOptions, List<String>> browserOptions) {
        Browser browser = this.playwright.chromium().launch(browserOptions.getBrowserOptions());
        return browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
    }

    @Override
    public BrowserContext createDockerInstance(BrowserOptions<BrowserType.ConnectOptions, List<String>> browserOptions) {
        Browser browser = this.playwright.chromium().connect(Platform.PlatformProperties.remotePlaywrightUrl);
        return browser.newContext();
    }

    /**
     * For info, check: https://www.lambdatest.com/support/docs/java-with-playwright/
     * @param browserOptions
     * @return
     */
    @Override
    public BrowserContext createLambdaInstance(BrowserOptions<JsonObject, JsonObject> browserOptions) {
        BrowserType chrome = this.playwright.chromium();
        try{
            String caps = URLEncoder.encode(browserOptions.getBrowserOptions().toString(), "utf-8");
        }catch (UnsupportedEncodingException e){
            throw new RuntimeException("Error encoding URL for lambda: " + e);
        }
        String cdpURL = Platform.PlatformProperties.lambdaPlaywrightURL + browserOptions.getBrowserOptions();
        Browser browser = chrome.connect(cdpURL);
        return browser.newContext();
    }
}
