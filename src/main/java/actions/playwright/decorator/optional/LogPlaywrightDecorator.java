package actions.playwright.decorator.optional;

import actions.Actions;
import com.microsoft.playwright.Locator;
import config_resources.config.Platform;
import io.qameta.allure.Allure;

import java.util.List;

public class LogPlaywrightDecorator implements Actions<String> {

    private final Actions<String> actions;

    public LogPlaywrightDecorator(Actions<String> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
//        Allure.addAttachment("Navigate", "text/plain", Platform.PlatformProperties.baseUrl + url);
        Allure.addAttachment("Navigate", "text/plain", url);
        this.actions.navigate(url);
    }

    @Override
    public void click(String element) {
        Allure.addAttachment("Click", "text/plain", "Element: " + element);
        this.actions.click(element);
    }

    @Override
    public void fillText(String element, String value) {
        Allure.addAttachment("Fill Text", "text/plain", "Value: " + value + "\nElement: " + element);
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(String element) {
        Allure.addAttachment("Double Click", "text/plain", "Element: " + element);
        this.actions.doubleClick(element);
    }

    @Override
    public void check(String element) {
        Allure.addAttachment("Check Checkbox", "text/plain", "Element: " + element);
        this.actions.check(element);
    }

    @Override
    public void uncheck(String element) {
        Allure.addAttachment("Uncheck Checkbox", "text/plain", "Element: " + element);
        this.actions.uncheck(element);
    }

    @Override
    public void hover(String element) {
        Allure.addAttachment("Hover", "text/plain", "Element: " + element);
        this.actions.hover(element);
    }

    @Override
    public void clear(String element) {
        Allure.addAttachment("Clear Element", "text/plain", "Element: " + element);
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(String element, String value) {
        Allure.addAttachment("Select From Drop-list By Value", "text/plain", "Value: " + value + "\nElement: " + element);
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(String element, int index) {
        Allure.addAttachment("Select From Drop-list By Index", "text/plain", "Index: " + index + "\nElement: " + element);
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        Allure.addAttachment("Switch to Tab", "text/plain", "Tab Index: " + tabOrder);
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(String locatorFrom, String locatorTo) {
        Allure.addAttachment("Drag and drop", "text/plain", "Drag from: " + locatorFrom + "\n" + "drop at: " + locatorTo);
        this.actions.dragAndDrop(locatorFrom, locatorTo);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(String element, String text) {
        Allure.addAttachment("Change text of element", "text/plain", "Changing the text of the element: " + element + " to: " + text);
        this.actions.changeElementText(element, text);
    }

    @Override
    public String getElementText(String element) {
        Allure.addAttachment("Get text of element", "text/plain", "Getting the text of the element: " + element);
        return this.actions.getElementText(element);
    }

    @Override
    public List<String> getElementTexts(String element) {
        Allure.addAttachment("Get texts of element", "text/plain", "Getting the texts of the element: " + element);
        return this.actions.getElementTexts(element);
    }
}
