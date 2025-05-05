package assertions.playwright.decorator;

import assertions.Assertions;
import com.microsoft.playwright.Locator;
import driver.DriverManager;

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


}
