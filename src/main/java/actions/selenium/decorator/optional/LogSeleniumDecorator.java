package actions.selenium.decorator.optional;

import actions.Actions;
import config_resources.config.Platform;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LogSeleniumDecorator implements Actions<By> {

    private final Actions<By> actions;

    public LogSeleniumDecorator(Actions<By> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        Allure.addAttachment("Navigate", "text/plain", Platform.PlatformProperties.baseUrl + url);
        this.actions.navigate(url);
    }

    @Override
    public void click(By element) {
        Allure.addAttachment("Click", "text/plain", "Element: " + element);
        this.actions.click(element);
    }

    @Override
    public void fillText(By element, String value) {
        Allure.addAttachment("Fill Text", "text/plain", "Value: " + value + "\nElement: " + element);
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(By element) {
        Allure.addAttachment("Double Click", "text/plain", "Element: " + element);
        this.actions.doubleClick(element);
    }

    @Override
    public void check(By element) {
        Allure.addAttachment("Check Checkbox", "text/plain", "Element: " + element);
        this.actions.check(element);
    }

    @Override
    public void uncheck(By element) {
        Allure.addAttachment("Uncheck Checkbox", "text/plain", "Element: " + element);
        this.actions.uncheck(element);
    }

    @Override
    public void hover(By element) {
        Allure.addAttachment("Hover", "text/plain", "Element: " + element);
        this.actions.hover(element);
    }

    @Override
    public void clear(By element) {
        Allure.addAttachment("Clear Element", "text/plain", "Element: " + element);
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(By element, String value) {
        Allure.addAttachment("Select From Drop-list By Value", "text/plain", "Value: " + value + "\nElement: " + element);
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(By element, int index) {
        Allure.addAttachment("Select From Drop-list By Index", "text/plain", "Index: " + index + "\nElement: " + element);
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        Allure.addAttachment("Switch to Tab", "text/plain", "Tab Index: " + tabOrder);
        this.actions.switchToCurrentTab(tabOrder);
    }
}
