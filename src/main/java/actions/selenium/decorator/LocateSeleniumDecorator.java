package actions.selenium.decorator;

import actions.Actions;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LocateSeleniumDecorator implements Actions<By> {

    private final Actions<WebElement> actions;

    public LocateSeleniumDecorator(Actions<WebElement> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.click(webElement);
    }

    @Override
    public void fillText(By element, String value) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.fillText(webElement, value);
    }

    @Override
    public void doubleClick(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.doubleClick(webElement);
    }

    @Override
    public void check(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.check(webElement);
    }

    @Override
    public void uncheck(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.uncheck(webElement);
    }

    @Override
    public void hover(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.hover(webElement);
    }

    @Override
    public void clear(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.clear(webElement);
    }

    @Override
    public void selectByValue(By element, String value) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.selectByValue(webElement, value);
    }

    @Override
    public void selectByIndex(By element, int index) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.actions.selectByIndex(webElement, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(By locatorFrom, By locatorTo) {
        WebElement from = DriverManager.getDriver().findElement(locatorFrom);
        WebElement to = DriverManager.getDriver().findElement(locatorTo);
        this.actions.dragAndDrop(from, to);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(By element, String text) {

    }

    @Override
    public String getElementText(By element) {
        return "";
    }

    @Override
    public List<String> getElementTexts(By element) {
        return List.of();
    }




}
