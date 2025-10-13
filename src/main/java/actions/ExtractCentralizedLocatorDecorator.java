package actions;

import locators.LocatorsContext;
import locators.centralized.CentralizedLocators;
import org.openqa.selenium.By;

import java.util.List;

public class ExtractCentralizedLocatorDecorator implements Actions<String>{

    private final Actions<String> actions;

    public ExtractCentralizedLocatorDecorator(Actions<String> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        String locator = CentralizedLocators.getInstance().getLocator(url);
        this.actions.navigate(locator);
    }

    @Override
    public void click(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.click(locator);
    }

    @Override
    public void fillText(String element, String value) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.fillText(locator, value);
    }

    @Override
    public void doubleClick(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.doubleClick(locator);
    }

    @Override
    public void check(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.check(locator);
    }

    @Override
    public void uncheck(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.uncheck(locator);
    }

    @Override
    public void hover(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.hover(locator);
    }

    @Override
    public void clear(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.clear(locator);
    }

    @Override
    public void selectByValue(String element, String value) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.selectByValue(locator, value);
    }

    @Override
    public void selectByIndex(String element, int index) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.selectByIndex(locator,index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(String locatorFrom, String locatorTo) {
        String locator1 = CentralizedLocators.getInstance().getLocator(locatorFrom);
        String locator2 = CentralizedLocators.getInstance().getLocator(locatorTo);
        this.actions.dragAndDrop(locator1, locator2);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(String element, String text) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.actions.changeElementText(locator, text);
    }

    @Override
    public String getElementText(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        return this.actions.getElementText(locator);
    }

    @Override
    public List<String> getElementTexts(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        return this.actions.getElementTexts(locator);
    }

}
