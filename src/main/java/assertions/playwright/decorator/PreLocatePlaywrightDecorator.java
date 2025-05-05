package assertions.playwright.decorator;

import assertions.Assertions;
import locators.LocatorsContext;
import org.openqa.selenium.By;

public class PreLocatePlaywrightDecorator implements Assertions<String> {

    private final Assertions<String> assertions;

    private final LocatorsContext context;

    public PreLocatePlaywrightDecorator(Assertions<String> assertions) {
        this.assertions = assertions;
        this.context = new LocatorsContext();
    }

    @Override
    public void assertElementIsPresent(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsPresent(locator);
    }

    @Override
    public void assertElementNotPresent(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementNotPresent(locator);
    }

    @Override
    public void assertElementVisible(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementVisible(locator);
    }

    @Override
    public void assertElementInvisible(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementInvisible(locator);
    }

    @Override
    public void assertElementIsChecked(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsChecked(locator);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsUnchecked(locator);
    }

    @Override
    public void assertElementIsEditable(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsEditable(locator);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsNotEditable(locator);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertSelectedTextEqual(locator,value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertSelectedTextNotEqual(locator, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementTextEqual(locator, text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementTextNotEqual(locator, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementValueEqual(locator, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementValueNotEqual(locator, value);
    }
}
