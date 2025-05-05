package driver.browser_options.playwright;

import com.microsoft.playwright.BrowserType;
import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;

import java.util.List;

public class PlaywrightDockerOptions implements BrowserOptions<BrowserType.ConnectOptions, List<String>> {


    @Override
    public BrowserType.ConnectOptions getBrowserOptions() {
        BrowserType.ConnectOptions connectOptions = new BrowserType.ConnectOptions();
        connectOptions.setTimeout(Platform.PlatformProperties.scriptTimeoutSeconds);
        connectOptions.setSlowMo(200);
        return connectOptions;
    }

    @Override
    public List<String> arguments(List<String> list) {
        return List.of();
    }
}
