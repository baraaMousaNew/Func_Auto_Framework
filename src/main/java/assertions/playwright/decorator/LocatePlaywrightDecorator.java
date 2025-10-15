package assertions.playwright.decorator;

import assertions.Assertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import driver.DriverCollection;
import driver.DriverManager;

import java.util.List;

public class LocatePlaywrightDecorator implements Assertions<String> {

    private final Assertions<Locator> assertions;

    public LocatePlaywrightDecorator(Assertions<Locator> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementIsPresent(locator);
    }

    @Override
    public void assertElementNotPresent(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementNotPresent(locator);
    }

    @Override
    public void assertElementVisible(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementVisible(locator);
    }

    @Override
    public void assertElementVisibleOfOrder(String element, int order) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementVisibleOfOrder(locator, order);
    }

    @Override
    public void assertElementInvisibleOfOrder(String element, int order) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementInvisibleOfOrder(locator, order);
    }

    @Override
    public void assertElementInvisible(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementInvisible(locator);
    }

    @Override
    public void assertElementIsChecked(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementIsChecked(locator);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementIsUnchecked(locator);
    }

    @Override
    public void assertElementIsEditable(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementIsEditable(locator);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementIsNotEditable(locator);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementTextEqual(locator, value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertSelectedTextNotEqual(locator, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementTextEqual(locator, text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementTextNotEqual(locator, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementValueEqual(locator, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementValueNotEqual(locator, value);
    }

    @Override
    public void assertPageUi(int height, int width) {
        Page page = DriverManager.getPage();
        page.waitForTimeout(3000);
        this.assertions.assertPageUi(height, width);
    }

    @Override
    public void assertElementUi(String element, int height, int width) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementUi(locator, height, width);
    }

    @Override
    public void assertElementStyle(String element, String cssProperty, String cssValue) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementStyle(locator, cssProperty, cssValue);
    }

    @Override
    public void assertElementTextContentEqual(String element, String text) {
        Locator locator = DriverManager.getPage().locator(element);
        this.assertions.assertElementTextContentEqual(locator, text);
    }

    @Override
    public String assertAIResponseSimilarity(String expected, String actual) {
        return this.assertions.assertAIResponseSimilarity(expected, actual);
    }

    @Override
    public String assertAIResponseSimilarityAR(String expected, String actual) {
        return this.assertions.assertAIResponseSimilarityAR(expected, actual);
    }

    @Override
    public String assertAIResponseHallucination(List<String> sources, String actual) {
        return this.assertions.assertAIResponseHallucination(sources, actual);
    }


}
