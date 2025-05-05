package driver.traffic;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import config_resources.config.Platform;
import driver.DriverManager;

import java.util.ArrayList;

public class PlaywrightCaptureTraffic implements CaptureTraffic<BrowserContext>{

    @Override
    public BrowserContext capture(BrowserContext driver, ArrayList<String> apis) {
        driver.onRequest(request -> {
            if (request.url().contains(Platform.PlatformProperties.apiHost)) {
                apis.add(request.method() + ":" + request.url());
            }
        });
        return driver;
    }
}
