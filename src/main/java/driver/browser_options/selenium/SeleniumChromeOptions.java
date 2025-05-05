package driver.browser_options.selenium;

import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;
import driver.browser_options.enums.BrowserArgs;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SeleniumChromeOptions implements BrowserOptions<ChromeOptions, List<String>> {
    /**
     * Check: https://www.selenium.dev/documentation/webdriver/browsers/chrome/
     * && https://peter.sh/experiments/chromium-command-line-switches/
     * @return
     */
    @Override
    public ChromeOptions getBrowserOptions() {
        ChromeOptions chromeOptions = new ChromeOptions();
        //setScriptTimeout is a Selenium Timeout that specifies the time to wait for an asynchronous script to finish execution before throwing an error.
        chromeOptions.setScriptTimeout(
                        Duration.ofMillis(Platform.PlatformProperties.scriptTimeoutSeconds)).
                setPageLoadTimeout(Duration.ofMillis(Platform.PlatformProperties.setPageLoadTimeout))
                .setImplicitWaitTimeout(Duration.ofMillis(Platform.PlatformProperties.setImplicitWaitTimeout))
                .addArguments(this.arguments(new ArrayList<String>()));
        return chromeOptions;
    }

    @Override
    public List<String> arguments(List<String> list) {
        HashMap<BrowserArgs, Boolean> args = new HashMap<>();
        args.put(BrowserArgs.HEADLESS, Platform.PlatformProperties.headless);
        args.put(BrowserArgs.MAXIMIZED, Platform.PlatformProperties.maximized);
        for(BrowserArgs key: args.keySet()){
            if(args.get(key)){
                list.add(key.label);
            }
        }
        return list;
    }
}
