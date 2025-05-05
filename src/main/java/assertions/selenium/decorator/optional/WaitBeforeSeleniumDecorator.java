package assertions.selenium.decorator.optional;

import assertions.Assertions;
import org.openqa.selenium.By;
import synchronization.selenium.element.ElementWait;

public class WaitBeforeSeleniumDecorator implements Assertions<By> {

    private final Assertions<By> assertions;

    public WaitBeforeSeleniumDecorator(Assertions<By> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(By element) {
        ElementWait.waitForElementIsNotPresent(element);
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementInvisible(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(By element) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(By element, String value) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertSelectedTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(By element, String value) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(By element, String text) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(By element, String text) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(By element, String value) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(By element, String value) {
        ElementWait.waitForElementPresent(element);
        this.assertions.assertElementValueNotEqual(element, value);
    }


}
