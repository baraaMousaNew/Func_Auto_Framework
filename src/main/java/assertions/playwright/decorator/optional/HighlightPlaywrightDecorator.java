package assertions.playwright.decorator.optional;

import assertions.Assertions;
import com.microsoft.playwright.Locator;

public class HighlightPlaywrightDecorator implements Assertions<Locator> {

    private final Assertions<Locator> assertions;

    public HighlightPlaywrightDecorator(Assertions<Locator> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(Locator element) {
        element.highlight();
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(Locator element) {
        element.highlight();
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(Locator element) {
        element.highlight();
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementInvisible(Locator element) {
        element.highlight();
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(Locator element) {
        element.highlight();
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(Locator element) {
        element.highlight();
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(Locator element) {
        element.highlight();
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(Locator element) {
        element.highlight();
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(Locator element, String value) {
        element.highlight();
        this.assertions.assertSelectedTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(Locator element, String value) {
        element.highlight();
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(Locator element, String text) {
        element.highlight();
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(Locator element, String text) {
        element.highlight();
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(Locator element, String value) {
        element.highlight();
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(Locator element, String value) {
        element.highlight();
        this.assertions.assertElementValueNotEqual(element, value);
    }

}
