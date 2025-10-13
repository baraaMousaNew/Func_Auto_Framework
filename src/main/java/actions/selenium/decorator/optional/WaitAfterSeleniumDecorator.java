package actions.selenium.decorator.optional;

import actions.Actions;
import org.openqa.selenium.WebElement;
import synchronization.PageWaitContext;

import java.util.List;

public class WaitAfterSeleniumDecorator implements Actions<WebElement> {

    private final Actions<WebElement> actions;

    public WaitAfterSeleniumDecorator(Actions<WebElement> actions) {
        this.actions = actions;
    }

    @Override
    public void navigate(String url) {
        this.actions.navigate(url);
        new PageWaitContext().getPageWait().waitPageFullyLoad();
    }

    @Override
    public void click(WebElement element) {
        this.actions.click(element);
        new PageWaitContext().getPageWait().waitPageFullyLoad();
    }

    @Override
    public void fillText(WebElement element, String value) {
        this.actions.fillText(element, value);
    }

    @Override
    public void doubleClick(WebElement element) {
        this.actions.doubleClick(element);
        new PageWaitContext().getPageWait().waitPageFullyLoad();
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
        new PageWaitContext().getPageWait().waitPageFullyLoad();
    }

    @Override
    public void dragAndDrop(WebElement locatorFrom, WebElement locatorTo) {
        this.actions.dragAndDrop(locatorFrom, locatorTo);
        new PageWaitContext().getPageWait().waitPageFullyLoad();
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
