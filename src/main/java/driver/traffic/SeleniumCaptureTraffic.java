package driver.traffic;

import com.google.gson.JsonObject;
import config_resources.config.Platform;
import driver.DriverCollection;
import org.json.simple.JSONObject;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.NetworkInterceptor;
import org.openqa.selenium.devtools.v135.network.Network;
import org.openqa.selenium.remote.http.Filter;
import org.openqa.selenium.remote.http.HttpResponse;

import java.io.FileWriter;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Optional;

public class SeleniumCaptureTraffic implements CaptureTraffic<ChromeDriver>{

    @Override
    public ChromeDriver capture(ChromeDriver driver, ArrayList<String> apis) {
        DevTools devTools = driver.getDevTools();
        devTools.createSession();
        devTools.send(Network.enable(Optional.empty(),
                Optional.empty(),
                Optional.empty()));
        devTools.addListener(Network.requestWillBeSent(), requestWillBeSent -> {
            if(requestWillBeSent.getRequest().getUrl().contains(Platform.PlatformProperties.apiHost)){
                apis.add(requestWillBeSent.getRequest().getMethod() + ":" + requestWillBeSent.getRequest().getUrl());
            }
        });
        return driver;
    }
}
