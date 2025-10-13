package assertions.selenium.decorator.optional;

import assertions.Assertions;
import auxiliary.StaticHelper;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LowlightSeleniumDecorator implements Assertions<WebElement> {

    private final Assertions<WebElement> assertions;

    public LowlightSeleniumDecorator(Assertions<WebElement> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(WebElement element) {
        this.assertions.assertElementIsPresent(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementNotPresent(WebElement element) {
        this.assertions.assertElementNotPresent(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementVisible(WebElement element) {
        this.assertions.assertElementVisible(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementVisibleOfOrder(WebElement element, int order) {

    }

    @Override
    public void assertElementInvisibleOfOrder(WebElement element, int order) {

    }

    @Override
    public void assertElementInvisible(WebElement element) {
        this.assertions.assertElementInvisible(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementIsChecked(WebElement element) {
        this.assertions.assertElementIsChecked(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementIsUnchecked(WebElement element) {
        this.assertions.assertElementIsUnchecked(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementIsEditable(WebElement element) {
        this.assertions.assertElementIsEditable(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementIsNotEditable(WebElement element) {
        this.assertions.assertElementIsNotEditable(element);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertSelectedTextEqual(WebElement element, String value) {
        this.assertions.assertSelectedTextEqual(element, value);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertSelectedTextNotEqual(WebElement element, String value) {
        this.assertions.assertSelectedTextNotEqual(element, value);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementTextEqual(WebElement element, String text) {
        this.assertions.assertElementTextEqual(element, text);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementTextNotEqual(WebElement element, String text) {
        this.assertions.assertElementTextNotEqual(element, text);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementValueEqual(WebElement element, String value) {
        this.assertions.assertElementValueEqual(element, value);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertElementValueNotEqual(WebElement element, String value) {
        this.assertions.assertElementValueNotEqual(element, value);
        StaticHelper.seleniumLowlight(element);
    }

    @Override
    public void assertPageUi(int height, int width) {

    }

    @Override
    public void assertElementUi(WebElement element, int height, int width) {

    }

    @Override
    public void assertElementStyle(WebElement element, String cssProperty, String cssValue) {

    }

    @Override
    public void assertElementTextContentEqual(WebElement element, String text) {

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
