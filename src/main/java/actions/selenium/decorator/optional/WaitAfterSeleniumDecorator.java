package actions.selenium.decorator.optional;

import actions.Actions;
import org.openqa.selenium.WebElement;
import synchronization.selenium.page.PageWaitContext;

public class WaitAfterSeleniumDecorator implements Actions<WebElement> {

    private final Actions<WebElement> actions;

    public WaitAfterSeleniumDecorator(Actions<WebElement> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
        PageWaitContext.getPageWait().waitPageFullyLoad();
    }

    @Override
    public void click(WebElement element) {
        this.actions.click(element);
        PageWaitContext.getPageWait().waitPageFullyLoad();
    }

    @Override
    public void fillText(WebElement element, String value) {
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(WebElement element) {
        this.actions.doubleClick(element);
        PageWaitContext.getPageWait().waitPageFullyLoad();
    }

    @Override
    public void check(WebElement element) {
        this.actions.check(element);
    }

    @Override
    public void uncheck(WebElement element) {
        this.actions.uncheck(element);
    }

    @Override
    public void hover(WebElement element) {
        this.actions.hover(element);
    }

    @Override
    public void clear(WebElement element) {
        this.actions.clear(element);
    }

    @Override
    public void selectByValue(WebElement element, String value) {
        this.actions.selectByValue(element, value);
    }

    @Override
    public void selectByIndex(WebElement element, int index) {
        this.actions.selectByIndex(element, index);
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        this.actions.switchToCurrentTab(tabOrder);
        PageWaitContext.getPageWait().waitPageFullyLoad();
    }

    @Override
    public void dragAndDrop(WebElement locatorFrom, WebElement locatorTo) {
        this.actions.dragAndDrop(locatorFrom, locatorTo);
        PageWaitContext.getPageWait().waitPageFullyLoad();
    }
}
