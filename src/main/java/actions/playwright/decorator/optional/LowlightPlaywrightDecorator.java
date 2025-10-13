package actions.playwright.decorator.optional;

import actions.Actions;
import com.microsoft.playwright.Locator;

import java.util.List;

public class LowlightPlaywrightDecorator implements Actions<Locator> {

    private final Actions<Locator> actions;

    public LowlightPlaywrightDecorator(Actions<Locator> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(Locator element) {
        this.actions.click(element);
    }

    @Override
    public void fillText(Locator element, String value) {
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(Locator element) {
        this.actions.doubleClick(element);
    }

    @Override
    public void check(Locator element) {
        this.actions.check(element);
    }

    @Override
    public void uncheck(Locator element) {
        this.actions.uncheck(element);
    }

    @Override
    public void hover(Locator element) {
        this.actions.hover(element);
    }

    @Override
    public void clear(Locator element) {
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(Locator element, String value) {
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(Locator element, int index) {
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(Locator locatorFrom, Locator locatorTo) {
        this.actions.dragAndDrop(locatorFrom, locatorTo);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(Locator element, String text) {
        this.actions.changeElementText(element, text);
    }

    @Override
    public String getElementText(Locator element) {
        return this.actions.getElementText(element);
    }

    @Override
    public List<String> getElementTexts(Locator element) {
        return this.actions.getElementTexts(element);
    }

}
