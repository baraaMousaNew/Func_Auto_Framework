package actions.selenium;

import actions.Actions;
import config_resources.config.Platform;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Set;

public class SeleniumActions implements Actions<WebElement> {

    @Override
    public void navigate(String url) {
//        DriverManager.getDriver().get(Platform.PlatformProperties.baseUrl + url);
        DriverManager.getDriver().get(url);
    }

    @Override
    public void click(WebElement element) {
        element.click();
    }

    @Override
    public void fillText(WebElement element, String value) {
        element.sendKeys(value);
    }

    @Override
    public void doubleClick(WebElement element) {
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(DriverManager.getDriver());
        actions.doubleClick(element);
    }

    @Override
    public void check(WebElement element) {
        element.click();
    }

    @Override
    public void uncheck(WebElement element) {
        element.click();
    }

    @Override
    public void hover(WebElement element) {
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(DriverManager.getDriver());
        actions.moveToElement(element);
    }

    @Override
    public void clear(WebElement element) {
        element.clear();
    }

    @Override
    public void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);
    }

    @Override
    public void selectByIndex(WebElement element, int index) {
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        Set<String> handles = DriverManager.getDriver().getWindowHandles();
        DriverManager.getDriver().switchTo().window((String)handles.toArray()[tabOrder]);
    }

    @Override
    public void dragAndDrop(WebElement locatorFrom, WebElement locatorTo) {
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(DriverManager.getDriver());
        actions.dragAndDrop(locatorFrom, locatorTo).build().perform();
    }

    @Override
    public void reloadPage() {
        DriverManager.getDriver().navigate().refresh();
    }

    @Override
    public void changeElementText(WebElement element, String text) {

    }

    @Override
    public String getElementText(WebElement element) {
        return "";
    }

    @Override
    public List<String> getElementTexts(WebElement element) {
        return List.of();
    }



}
