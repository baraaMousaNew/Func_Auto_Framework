package actions.selenium.decorator.optional;

import actions.Actions;
import org.openqa.selenium.By;
import synchronization.ElementWaitContext;
import synchronization.selenium.element.SeleniumElementWait;

import java.util.List;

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
        new ElementWaitContext().getElementWait().waitForElementClickable(element);
        this.actions.click(element);
    }

    @Override
    public void fillText(By element, String value) {
        new ElementWaitContext().getElementWait().waitForElementVisible(element);
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(By element) {
        new ElementWaitContext().getElementWait().waitForElementClickable(element);
        this.actions.doubleClick(element);
    }

    @Override
    public void check(By element) {
        new ElementWaitContext().getElementWait().waitForElementClickable(element);
        this.actions.check(element);
    }

    @Override
    public void uncheck(By element) {
        new ElementWaitContext().getElementWait().waitForElementClickable(element);
        this.actions.uncheck(element);
    }

    @Override
    public void hover(By element) {
        new ElementWaitContext().getElementWait().waitForElementVisible(element);
        this.actions.hover(element);
    }

    @Override
    public void clear(By element) {
        new ElementWaitContext().getElementWait().waitForElementVisible(element);
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(By element, String value) {
        new ElementWaitContext().getElementWait().waitForElementVisible(element);
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(By element, int index) {
        new ElementWaitContext().getElementWait().waitForElementVisible(element);
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
    }

    @Override
    public void dragAndDrop(By locatorFrom, By locatorTo) {
        new ElementWaitContext().getElementWait().waitForElementVisible(locatorFrom);
        new ElementWaitContext().getElementWait().waitForElementVisible(locatorTo);
        this.actions.dragAndDrop(locatorFrom, locatorTo);
    }

    @Override
    public void reloadPage() {
        this.actions.reloadPage();
    }

    @Override
    public void changeElementText(By element, String text) {

    }

    @Override
    public String getElementText(By element) {
        return "";
    }

    @Override
    public List<String> getElementTexts(By element) {
        return List.of();
    }



}
