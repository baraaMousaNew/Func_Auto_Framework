package driver.browser_options.playwright;

import com.microsoft.playwright.BrowserType;
import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;
import driver.browser_options.enums.BrowserArgs;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PlaywrightChromeOptions implements BrowserOptions<BrowserType.LaunchOptions> {


    @Override
    public BrowserType.LaunchOptions getBrowserOptions() {
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions();
        launchOptions.setArgs(this.arguments(new ArrayList<>()));
        return launchOptions;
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
