package synchronization.selenium.element;

import config_resources.config.Platform;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import synchronization.ElementWait;

import java.time.Duration;

public class SeleniumElementWait implements ElementWait<By,WebElement> {

    public WebElement waitForElementPresent(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.presenceOfElementLocated(element)));
    }

    public void waitForElementIsNotPresent(By element){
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

    public boolean waitForFieldBeEmpty(WebElement element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.textToBePresentInElementValue(element, "")));
    }

    public WebElement waitForElementVisible(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(element)));
    }

    public WebElement waitForElementClickable(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
    }

    public WebElement waitForElementClickableAlt(WebElement element) {
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
    }

    public WebElement waitForElementVisibleAlt(WebElement element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.visibilityOf(element)));
    }

    public boolean waitForElementInvisible(By element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.invisibilityOfElementLocated(element)));
    }

    public boolean waitForElementInvisibleAlt(WebElement element){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.invisibilityOf(element)));
    }

    public boolean waitForAttributeValueAlt(WebElement element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeToBe(element, attributeName, attributeValue)));
    }

    public boolean waitForAttributeValue(By element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeToBe(element, attributeName, attributeValue)));
    }

    public boolean waitForAttributeValueContainAlt(WebElement element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeContains(element, attributeName, attributeValue)));
    }

    public boolean waitForAttributeValueContain(By element, String attributeName, String attributeValue){
        WebDriver webDriver = DriverManager.getDriver();
        WebDriverWait webDriverWait = new WebDriverWait(webDriver,
                Duration.ofMillis(Platform.PlatformProperties.explicitWaitTimeout));
        return webDriverWait.until(ExpectedConditions.refreshed(ExpectedConditions.attributeContains(element, attributeName, attributeValue)));
    }

    @Override
    public WebElement waitForElementDisabled(By element) {
        return null;
    }
}
