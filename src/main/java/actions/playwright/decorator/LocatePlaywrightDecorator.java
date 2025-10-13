package actions.playwright.decorator;

import actions.Actions;
import com.microsoft.playwright.Locator;
import driver.DriverManager;

import java.util.List;

public class LocatePlaywrightDecorator implements Actions<String> {

    private final Actions<Locator> actions;

    public LocatePlaywrightDecorator(Actions<Locator> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.click(locator);
    }

    @Override
    public void fillText(String element, String value) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.fillText(locator, value);
    }

    @Override
    public void doubleClick(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.doubleClick(locator);
    }

    @Override
    public void check(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.click(locator);
    }

    @Override
    public void uncheck(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.uncheck(locator);
    }

    @Override
    public void hover(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.hover(locator);
    }

    @Override
    public void clear(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.clear(locator);
    }

    @Override
    public void selectByValue(String element, String value) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.selectByValue(locator, value);
    }

    @Override
    public void selectByIndex(String element, int index) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.selectByIndex(locator, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(String locatorFrom, String locatorTo) {
        Locator from = DriverManager.getPage().locator(locatorFrom);
        Locator to = DriverManager.getPage().locator(locatorTo);
        this.actions.dragAndDrop(from, to);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(String element, String text) {
        Locator locator = DriverManager.getPage().locator(element);
        this.actions.changeElementText(locator, text);
    }

    @Override
    public String getElementText(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        return this.actions.getElementText(locator);
    }

    @Override
    public List<String> getElementTexts(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        return this.actions.getElementTexts(locator);
    }

}
