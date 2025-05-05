package driver.products.firefox_product;

import com.google.gson.JsonObject;
import com.microsoft.playwright.*;
import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class PlaywrightFireFox implements Firefox<BrowserContext, BrowserType.LaunchOptions, BrowserContext, BrowserType.ConnectOptions, List<String>, JsonObject> {

    private final Playwright playwright;

    public PlaywrightFireFox() {
        this.playwright = Playwright.create();
    }

    @Override
    public  BrowserContext createLocalInstance(BrowserOptions<BrowserType.LaunchOptions, List<String>> browserOptions) {
        Browser browser = this.playwright.firefox().launch(browserOptions.getBrowserOptions());
        return browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
    }

    @Override
    public  BrowserContext createDockerInstance(BrowserOptions<BrowserType.ConnectOptions, List<String>> browserOptions) {
        Browser browser = this.playwright.firefox().connect(Platform.PlatformProperties.remotePlaywrightUrl);
        return browser.newContext();
    }

    /**
     * For info, check: https://www.lambdatest.com/support/docs/java-with-playwright/
     * @param browserOptions
     * @return
     */
    @Override
    public BrowserContext createLambdaInstance(BrowserOptions<JsonObject, JsonObject> browserOptions) {
        BrowserType firefox = this.playwright.firefox();
        try{
            String caps = URLEncoder.encode(browserOptions.getBrowserOptions().toString(), "utf-8");
        }catch (UnsupportedEncodingException e){
            throw new RuntimeException("Error encoding URL for lambda: " + e);
        }
        String cdpURL = Platform.PlatformProperties.lambdaPlaywrightURL + browserOptions.getBrowserOptions();
        Browser browser = firefox.connect(cdpURL);
        return browser.newContext();
    }


}
