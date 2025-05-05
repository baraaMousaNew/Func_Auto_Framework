package synchronization.selenium.page;

import config_resources.config.Platform;
import driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class NextJSPageWait implements PageWait{

    @Override
    public void waitPageFullyLoad() {
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(Platform.PlatformProperties.explicitWaitTimeout));
        wait.until(driver ->
                ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
        wait.until(driver -> {
            String script =
                    "return window.performance && " +
                            "window.performance.getEntriesByType && " +
                            "window.performance.getEntriesByType('resource').filter(" +
                            "r => !r.responseEnd && r.initiatorType !== 'xmlhttprequest'" +
                            ").length === 0";
            return (Boolean) ((JavascriptExecutor) driver).executeScript(script);
        });
    }
}
