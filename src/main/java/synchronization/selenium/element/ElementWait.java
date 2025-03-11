package synchronization.selenium.element;

import config_resources.config.Platform;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementWait {

    public static WebElement waitForElementPresent(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(element)));
    }

    public static void waitForElementIsNotPresent(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        webDriverWait.until(driver -> {
            try{
                driver.findElement(element);
                return false;
            }catch (NoSuchElementException e){
                return true;
            }
        });
    }

    public static boolean waitForFieldBeEmpty(WebElement element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.textToBePresentInElementValue(element, "")));
    }

    public static WebElement waitForElementVisible(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(element)));
    }

    public static WebElement waitForElementClickable(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
    }

    public static WebElement waitForElementClickable(WebElement element) {
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
    }

    public static WebElement waitForElementVisible(WebElement element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(element)));
    }

    public static Boolean waitForElementInvisible(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.invisibilityOfElementLocated(element)));
    }

    public static Boolean waitForElementInvisible(WebElement element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.invisibilityOf(element)));
    }

    public static Boolean waitForAttributeValue(WebElement element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeToBe(element, attributeName, attributeValue)));
    }

    public static Boolean waitForAttributeValue(By element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeToBe(element, attributeName, attributeValue)));
    }

    public static Boolean waitForAttributeValueContain(WebElement element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeContains(element, attributeName, attributeValue)));
    }

    public static Boolean waitForAttributeContain(By element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeContains(element, attributeName, attributeValue)));
    }
}
