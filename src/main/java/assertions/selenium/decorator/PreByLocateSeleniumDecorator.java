package assertions.selenium.decorator;

import assertions.Assertions;
import locators.LocatorsContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PreByLocateSeleniumDecorator implements Assertions<String> {

    private final Assertions<By> assertions;

    private final LocatorsContext context;

    public PreByLocateSeleniumDecorator(Assertions<By> assertions) {
        this.assertions = assertions;
        this.context = new LocatorsContext();
    }


    @Override
    public void assertElementIsPresent(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementIsPresent(byElement);
    }

    @Override
    public void assertElementNotPresent(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementNotPresent(byElement);
    }

    @Override
    public void assertElementVisible(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementVisible(byElement);
    }

    @Override
    public void assertElementVisibleOfOrder(String element, int order) {

    }

    @Override
    public void assertElementInvisibleOfOrder(String element, int order) {

    }

    @Override
    public void assertElementInvisible(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementInvisible(byElement);
    }

    @Override
    public void assertElementIsChecked(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementIsChecked(byElement);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementIsUnchecked(byElement);
    }

    @Override
    public void assertElementIsEditable(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementIsEditable(byElement);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementIsNotEditable(byElement);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertSelectedTextEqual(byElement, value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertSelectedTextNotEqual(byElement, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementTextEqual(byElement,text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementTextNotEqual(byElement, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementValueEqual(byElement, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        By byElement = this.context.getLocatorType(element).seleniumFormat();
        this.assertions.assertElementValueNotEqual(byElement, value);
    }

    @Override
    public void assertPageUi(int height, int width) {

    }

    @Override
    public void assertElementUi(String element, int height, int width) {

    }

    @Override
    public void assertElementStyle(String element, String cssProperty, String cssValue) {

    }

    @Override
    public void assertElementTextContentEqual(String element, String text) {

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
