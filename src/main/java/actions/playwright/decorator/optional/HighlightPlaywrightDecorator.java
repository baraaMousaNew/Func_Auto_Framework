package actions.playwright.decorator.optional;

import actions.Actions;
import com.microsoft.playwright.Locator;

import java.util.List;

public class HighlightPlaywrightDecorator implements Actions<Locator> {

    private final Actions<Locator> actions;

    public HighlightPlaywrightDecorator(Actions<Locator> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(Locator element) {
        element.highlight();
        this.actions.click(element);
    }

    @Override
    public void fillText(Locator element, String value) {
        element.highlight();
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(Locator element) {
        element.highlight();
        this.actions.doubleClick(element);
    }

    @Override
    public void check(Locator element) {
        element.highlight();
        this.actions.check(element);
    }

    @Override
    public void uncheck(Locator element) {
        element.highlight();
        this.actions.uncheck(element);
    }

    @Override
    public void hover(Locator element) {
        element.highlight();
        this.actions.hover(element);
    }

    @Override
    public void clear(Locator element) {
        element.highlight();
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(Locator element, String value) {
        element.highlight();
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(Locator element, int index) {
        element.highlight();
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(Locator locatorFrom, Locator locatorTo) {
        locatorFrom.highlight();
        locatorTo.highlight();
        this.actions.dragAndDrop(locatorFrom, locatorTo);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(Locator element, String text) {
        element.highlight();
        this.actions.changeElementText(element, text);
    }

    @Override
    public String getElementText(Locator element) {
        element.highlight();
        return this.actions.getElementText(element);
    }

    @Override
    public List<String> getElementTexts(Locator element) {
        element.highlight();
        return this.actions.getElementTexts(element);
    }

}
