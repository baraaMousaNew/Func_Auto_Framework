package actions.selenium.decorator.optional;

import actions.Actions;
import org.openqa.selenium.By;
import synchronization.selenium.element.ElementWait;

public class WaitBeforeSeleniumDecorator implements Actions<By> {

    private final Actions<By> actions;

    public WaitBeforeSeleniumDecorator(Actions<By> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
    }

    @Override
    public void click(By element) {
        ElementWait.waitForElementClickable(element);
        this.actions.click(element);
    }

    @Override
    public void fillText(By element, String value) {
        ElementWait.waitForElementVisible(element);
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(By element) {
        ElementWait.waitForElementClickable(element);
        this.actions.doubleClick(element);
    }

    @Override
    public void check(By element) {
        ElementWait.waitForElementClickable(element);
        this.actions.check(element);
    }

    @Override
    public void uncheck(By element) {
        ElementWait.waitForElementClickable(element);
        this.actions.uncheck(element);
    }

    @Override
    public void hover(By element) {
        ElementWait.waitForElementVisible(element);
        this.actions.hover(element);
    }

    @Override
    public void clear(By element) {
        ElementWait.waitForElementVisible(element);
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(By element, String value) {
        ElementWait.waitForElementVisible(element);
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(By element, int index) {
        ElementWait.waitForElementVisible(element);
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(By locatorFrom, By locatorTo) {
        ElementWait.waitForElementVisible(locatorFrom);
        ElementWait.waitForElementVisible(locatorTo);
        this.actions.dragAndDrop(locatorFrom, locatorTo);
    }
}
