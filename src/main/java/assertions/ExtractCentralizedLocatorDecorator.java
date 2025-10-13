package assertions;

import actions.Actions;
import locators.centralized.CentralizedLocators;

import java.util.List;

public class ExtractCentralizedLocatorDecorator implements Assertions<String>{

    private final Assertions<String> assertions;

    public ExtractCentralizedLocatorDecorator(Assertions<String> assertions) {
        this.assertions = assertions;
    }


    @Override
    public void assertElementIsPresent(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementIsPresent(locator);
    }

    @Override
    public void assertElementNotPresent(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementNotPresent(locator);
    }

    @Override
    public void assertElementVisible(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementVisible(locator);
    }

    @Override
    public void assertElementVisibleOfOrder(String element, int order) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementVisibleOfOrder(locator, order);
    }

    @Override
    public void assertElementInvisibleOfOrder(String element, int order) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementInvisibleOfOrder(locator, order);
    }

    @Override
    public void assertElementInvisible(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementInvisible(locator);
    }

    @Override
    public void assertElementIsChecked(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementIsChecked(locator);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementIsUnchecked(locator);
    }

    @Override
    public void assertElementIsEditable(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementIsEditable(locator);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementIsNotEditable(locator);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertSelectedTextEqual(locator, value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertSelectedTextNotEqual(locator, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementTextEqual(locator, text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementTextNotEqual(locator, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementValueEqual(locator, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementValueNotEqual(locator, value);
    }

    @Override
    public void assertPageUi(int height, int width) {
        this.assertions.assertPageUi(height, width);
    }

    @Override
    public void assertElementUi(String element, int height, int width) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementUi(locator, height, width);
    }

    @Override
    public void assertElementStyle(String element, String cssProperty, String cssValue) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementStyle(locator, cssProperty, cssValue);
    }

    @Override
    public void assertElementTextContentEqual(String element, String text) {
        String locator = CentralizedLocators.getInstance().getLocator(element);
        this.assertions.assertElementTextContentEqual(locator, text);
    }

    @Override
    public String assertAIResponseSimilarity(String expected, String actual) {
        return this.assertions.assertAIResponseSimilarity(expected, actual);
    }

    @Override
    public String assertAIResponseHallucination(List<String> sources, String actual) {
        return this.assertions.assertAIResponseHallucination(sources, actual);
    }
}
