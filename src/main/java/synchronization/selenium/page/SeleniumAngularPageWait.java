package synchronization.selenium.page;

import config_resources.config.Platform;
import driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import synchronization.PageWait;

import java.time.Duration;

public class SeleniumAngularPageWait implements PageWait {

    private boolean isAngularPresent() {
        String angularPresentScript =
                "return !!(window.getAllAngularTestabilities || " +
                        "document.querySelector('.ng-app-element, [ng-version]') || " +
                        "document.querySelector('script[src*=\"angular.js\"], script[src*=\"angular.min.js\"]'))";
        return (Boolean) ((JavascriptExecutor) DriverManager.getDriver()).executeScript(angularPresentScript);
    }

    @Override
    public void waitPageFullyLoad() {
        if (!isAngularPresent()) {
            System.out.println("Angular is not detected on this page. Skipping Angular-specific wait.");
            return;
        }
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        String angularReadyScript =
                "var callback = arguments[arguments.length - 1];" +
                        "if (window.getAllAngularTestabilities) {" +
                        "var testabilities = window.getAllAngularTestabilities();" +
                        "var count = testabilities.length;" +
                        "var decrement = function() {" +
                        "count--;" +
                        "if (count === 0) {" +
                        "callback(true);" +
                        "}" +
                        "};" +
                        "testabilities.forEach(function(testability) {" +
                        "testability.whenStable(decrement);" +
                        "});" +
                        "} else {" +
                        "callback(true);" +
                        "}";

        webDriverWait.until((ExpectedCondition<Boolean>) driver ->
                (Boolean) ((JavascriptExecutor) driver).executeAsyncScript(angularReadyScript));
    }
}
