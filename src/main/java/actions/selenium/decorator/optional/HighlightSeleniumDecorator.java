package actions.selenium.decorator.optional;


import actions.Actions;
import auxiliary.Colors;
import auxiliary.StaticHelper;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HighlightSeleniumDecorator implements Actions<WebElement> {

    private final Actions<WebElement> actions;

    public HighlightSeleniumDecorator(Actions<WebElement> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.click(element);
    }

    @Override
    public void fillText(WebElement element, String value) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.doubleClick(element);
    }

    @Override
    public void check(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.check(element);
    }

    @Override
    public void uncheck(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.uncheck(element);
    }

    @Override
    public void hover(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.hover(element);
    }

    @Override
    public void clear(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(WebElement element, String value) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(WebElement element, int index) {
        StaticHelper.seleniumHighlight(element, Colors.RED);
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(WebElement locatorFrom, WebElement locatorTo) {
        StaticHelper.seleniumHighlight(locatorFrom, Colors.RED);
        StaticHelper.seleniumHighlight(locatorTo, Colors.RED);
        this.actions.dragAndDrop(locatorFrom, locatorTo);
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
