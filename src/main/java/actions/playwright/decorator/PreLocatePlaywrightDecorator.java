package actions.playwright.decorator;

import actions.Actions;
import com.microsoft.playwright.Locator;
import locators.LocatorsContext;

import java.util.List;

public class PreLocatePlaywrightDecorator implements Actions<String> {

    private final Actions<String> actions;

    private final LocatorsContext context;

    public PreLocatePlaywrightDecorator(Actions<String> actions) {
        this.actions = actions;
        this.context = new LocatorsContext();
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.click(locator);
    }

    @Override
    public void fillText(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.fillText(locator, value);
    }

    @Override
    public void doubleClick(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.doubleClick(locator);
    }

    @Override
    public void check(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.check(locator);
    }

    @Override
    public void uncheck(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.uncheck(locator);
    }

    @Override
    public void hover(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.hover(locator);
    }

    @Override
    public void clear(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.clear(locator);
    }

    @Override
    public void selectByValue(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.selectByValue(locator, value);
    }

    @Override
    public void selectByIndex(String element, int index) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.selectByIndex(locator, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(String locatorFrom, String locatorTo) {
        String locator1 = this.context.getLocatorType(locatorFrom).playwrightFormat();
        String locator2 = this.context.getLocatorType(locatorTo).playwrightFormat();
        this.actions.dragAndDrop(locator1, locator2);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(String element, String text) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.actions.changeElementText(locator, text);
    }

    @Override
    public String getElementText(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        return this.actions.getElementText(locator);
    }

    @Override
    public List<String> getElementTexts(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        return this.actions.getElementTexts(locator);
    }

}
