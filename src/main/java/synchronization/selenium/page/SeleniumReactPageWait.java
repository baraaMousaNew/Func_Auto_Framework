package synchronization.selenium.page;

import config_resources.config.Platform;
import driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import synchronization.PageWait;

import java.time.Duration;

public class SeleniumReactPageWait implements PageWait {

    @Override
    public void waitPageFullyLoad() {
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(Platform.PlatformProperties.explicitWaitTimeout));

        // JavaScript to check if React app is ready and no network requests are pending
        String reactReadyScript =
                "return document.readyState === 'complete' && " +
                        "window.performance.getEntriesByType('resource').filter(r => !r.responseEnd).length === 0 && " +
                        "(typeof window.jQuery === 'undefined' || jQuery.active === 0)";

        wait.until(driver -> ((JavascriptExecutor) driver).executeScript(reactReadyScript));
    }

//    public static void waitForReactVariable(WebDriver driver, int timeoutInSeconds) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
//        wait.until(driver -> ((JavascriptExecutor) driver)
//                .executeScript("return typeof window.yourAppReadyVariable !== 'undefined'"));
//    }
}
