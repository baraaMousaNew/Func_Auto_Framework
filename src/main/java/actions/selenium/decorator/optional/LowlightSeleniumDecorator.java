package actions.selenium.decorator.optional;

import actions.Actions;
import auxiliary.StaticHelper;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LowlightSeleniumDecorator implements Actions<WebElement> {

    private final Actions<WebElement> actions;

    public LowlightSeleniumDecorator(Actions<WebElement> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(WebElement element) {
        this.actions.click(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void fillText(WebElement element, String value) {
        this.actions.fillText(element, value);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void doubleClick(WebElement element) {
        this.actions.doubleClick(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void check(WebElement element) {
        this.actions.check(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void uncheck(WebElement element) {
        this.actions.uncheck(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void hover(WebElement element) {
        this.actions.hover(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void clear(WebElement element) {
        this.actions.clear(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void selectByValue(WebElement element, String value) {
        this.actions.selectByValue(element, value);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void selectByIndex(WebElement element, int index) {
        this.actions.selectByIndex(element, index);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(WebElement locatorFrom, WebElement locatorTo) {
        this.actions.dragAndDrop(locatorFrom, locatorTo);
        StaticHelper.seleniumLowlight(locatorFrom);
        StaticHelper.seleniumLowlight(locatorTo);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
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
