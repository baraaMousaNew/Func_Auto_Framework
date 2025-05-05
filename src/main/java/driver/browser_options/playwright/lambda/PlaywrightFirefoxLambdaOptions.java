package driver.browser_options.playwright.lambda;

import com.google.gson.JsonObject;
import config_resources.config.Platform;
import driver.browser_options.BrowserOptions;
import driver.enums.WebBrowsersEnum;

public class PlaywrightFirefoxLambdaOptions implements BrowserOptions<JsonObject, JsonObject> {


    @Override
    public JsonObject getBrowserOptions() {
        JsonObject capabilities = new JsonObject();
        capabilities.addProperty("browserName", WebBrowsersEnum.FIREFOX.label);
        capabilities.addProperty("browserVersion", Platform.PlatformProperties.cbtBrowserVersion);
        capabilities.add("LT:Options", this.arguments(new JsonObject()));
        return capabilities;
    }

    @Override
    public JsonObject arguments(JsonObject arguments) {
        arguments.addProperty("platformName", Platform.PlatformProperties.cbtPlatform);
//        arguments.addProperty("name", "Playwright Test");
//        arguments.addProperty("build", "Playwright Testing in Java");
        arguments.addProperty("user", Platform.PlatformProperties.lambdaUsername);
        arguments.addProperty("accessKey", Platform.PlatformProperties.lambdaAccessKey);
        return arguments;
    }
}
