package assertions.playwright.decorator.optional;

import assertions.Assertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import driver.DriverManager;

import java.util.List;

public class WaitPlaywrightDecorator implements Assertions<Locator> {

    private final Assertions<Locator> assertions;

    public WaitPlaywrightDecorator(Assertions<Locator> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(Locator element) {
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(Locator element) {
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(Locator element) {
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementVisibleOfOrder(Locator element, int order) {
        this.assertions.assertElementVisibleOfOrder(element, order);
    }

    @Override
    public void assertElementInvisibleOfOrder(Locator element, int order) {
        this.assertions.assertElementInvisibleOfOrder(element, order);
    }

    @Override
    public void assertElementInvisible(Locator element) {
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(Locator element) {
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(Locator element) {
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(Locator element) {
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(Locator element) {
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(Locator element, String value) {
        this.assertions.assertSelectedTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(Locator element, String value) {
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(Locator element, String text) {
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(Locator element, String text) {
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(Locator element, String value) {
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(Locator element, String value) {
        this.assertions.assertElementValueNotEqual(element, value);
    }

    @Override
    public void assertPageUi(int height, int width) {
        this.assertions.assertPageUi(height, width);
    }

    @Override
    public void assertElementUi(Locator element, int height, int width) {
        this.assertions.assertElementUi(element, height, width);
    }

    @Override
    public void assertElementStyle(Locator element, String cssProperty, String cssValue) {
        this.assertions.assertElementStyle(element, cssProperty, cssValue);
    }

    @Override
    public void assertElementTextContentEqual(Locator element, String text) {
        this.assertions.assertElementTextContentEqual(element, text);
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
