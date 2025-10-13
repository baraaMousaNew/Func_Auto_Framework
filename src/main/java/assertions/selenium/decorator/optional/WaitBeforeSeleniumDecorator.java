package assertions.selenium.decorator.optional;

import assertions.Assertions;
import org.openqa.selenium.By;
import synchronization.ElementWait;
import synchronization.ElementWaitContext;
import synchronization.selenium.element.SeleniumElementWait;

import java.util.List;

public class WaitBeforeSeleniumDecorator implements Assertions<By> {

    private final Assertions<By> assertions;

    public WaitBeforeSeleniumDecorator(Assertions<By> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(By element) {
        new ElementWaitContext().getElementWait().waitForElementIsNotPresent(element);
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementVisibleOfOrder(By element, int order) {

    }

    @Override
    public void assertElementInvisibleOfOrder(By element, int order) {

    }

    @Override
    public void assertElementInvisible(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(By element) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(By element, String value) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertSelectedTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(By element, String value) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(By element, String text) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(By element, String text) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(By element, String value) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(By element, String value) {
        new ElementWaitContext().getElementWait().waitForElementPresent(element);
        this.assertions.assertElementValueNotEqual(element, value);
    }

    @Override
    public void assertPageUi(int height, int width) {

    }

    @Override
    public void assertElementUi(By element, int height, int width) {

    }

    @Override
    public void assertElementStyle(By element, String cssProperty, String cssValue) {

    }

    @Override
    public void assertElementTextContentEqual(By element, String text) {

    }

    @Override
    public String assertAIResponseSimilarity(String expected, String actual) {
        return null;
    }

    @Override
    public String assertAIResponseHallucination(List<String> sources, String actual) {
        return null;
    }


}
