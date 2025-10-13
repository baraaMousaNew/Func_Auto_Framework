package actions.selenium.decorator;

import actions.Actions;
import locators.LocatorsContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PreByLocateSeleniumDecorator implements Actions<String> {

    private final Actions<By> actions;

    private final LocatorsContext context;

    public PreByLocateSeleniumDecorator(Actions<By> actions) {
        this.actions = actions;
        this.context = new LocatorsContext();
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(String element) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.click(locator);
    }

    @Override
    public void fillText(String element, String value) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.fillText(locator, value);
    }

    @Override
    public void doubleClick(String element) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.doubleClick(locator);
    }

    @Override
    public void check(String element) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.check(locator);
    }

    @Override
    public void uncheck(String element) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.uncheck(locator);
    }

    @Override
    public void hover(String element) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.hover(locator);
    }

    @Override
    public void clear(String element) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.clear(locator);
    }

    @Override
    public void selectByValue(String element, String value) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.selectByValue(locator, value);
    }

    @Override
    public void selectByIndex(String element, int index) {
        By locator = this.context.getLocatorType(element).seleniumFormat();
        this.actions.selectByIndex(locator, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(String locatorFrom, String locatorTo) {
        By from = this.context.getLocatorType(locatorFrom).seleniumFormat();
        By to = this.context.getLocatorType(locatorTo).seleniumFormat();
        this.actions.dragAndDrop(from, to);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(String element, String text) {

    }

    @Override
    public String getElementText(String element) {
        return "";
    }

    @Override
    public List<String> getElementTexts(String element) {
        return List.of();
    }




}
