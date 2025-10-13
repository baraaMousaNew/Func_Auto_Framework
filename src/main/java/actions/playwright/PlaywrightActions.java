package actions.playwright;

import actions.Actions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.ScreenshotAnimations;
import com.microsoft.playwright.options.SelectOption;
import config_resources.config.Platform;
import driver.DriverCollection;
import driver.DriverManager;
import screenshots.ScreenshotContext;

import java.nio.file.Paths;
import java.util.List;

public class PlaywrightActions implements Actions<Locator> {


    @Override
    public void navigate(String url) {
//        DriverManager.getPage().navigate(Platform.PlatformProperties.baseUrl + url);
        DriverManager.getPage().navigate(url);
    }

    @Override
    public void click(Locator element) {
        element.click();
    }

    @Override
    public void fillText(Locator element, String value) {
        element.fill(value);
    }

    @Override
    public void doubleClick(Locator element) {
        element.dblclick();
    }

    @Override
    public void check(Locator element) {
        element.check();
    }

    @Override
    public void uncheck(Locator element) {
        element.uncheck();
    }

    @Override
    public void hover(Locator element) {
        element.hover();
    }

    @Override
    public void clear(Locator element) {
        element.clear();
    }

    @Override
    public void selectByValue(Locator element, String value) {
        element.selectOption(value);
    }

    @Override
    public void selectByIndex(Locator element, int index) {
        element.selectOption(new SelectOption().setIndex(index));
    }

    @Override
    public void switchToCurrentTab(int tabOrder) {
        List<Page> pages = DriverManager.getContext().pages();
        DriverManager.setPage(pages.get(tabOrder));
    }

    @Override
    public void dragAndDrop(Locator locatorFrom, Locator locatorTo) {
        locatorFrom.dragTo(locatorTo);
    }

    @Override
    public void reloadPage() {
        DriverManager.getPage().reload();
    }

    @Override
    public void changeElementText(Locator element, String text) {
        element.evaluate("el => el.textContent = '" + text + "'");
    }

    @Override
    public String getElementText(Locator element) {
        return element.textContent();
    }

    @Override
    public List<String> getElementTexts(Locator element) {
        return element.allTextContents();
    }


}
