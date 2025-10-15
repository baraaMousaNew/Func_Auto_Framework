package assertions.playwright.decorator.optional;

import assertions.Assertions;
import io.qameta.allure.Allure;

import java.util.List;

public class LogPlaywrightDecorator implements Assertions<String> {

    private final Assertions<String> assertions;

    public LogPlaywrightDecorator(Assertions<String> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(String element) {
        Allure.addAttachment("Assert Element Present", "text/plain", "Element: " + element);
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(String element) {
        Allure.addAttachment("Assert Element Not Present", "text/plain", "Element: " + element);
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(String element) {
        Allure.addAttachment("Assert Element is Visible", "text/plain", "Element: " + element);
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementVisibleOfOrder(String element, int order) {
        Allure.addAttachment("Assert Element of order is Visible", "text/plain", "Element: " + element + "\nOrder: " + order);
        this.assertions.assertElementVisibleOfOrder(element, order);
    }

    @Override
    public void assertElementInvisibleOfOrder(String element, int order) {
        Allure.addAttachment("Assert Element of order is Invisible", "text/plain", "Element: " + element + "\nOrder: " + order);
        this.assertions.assertElementInvisibleOfOrder(element, order);
    }

    @Override
    public void assertElementInvisible(String element) {
        Allure.addAttachment("Assert Element is Invisible", "text/plain", "Element: " + element);
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(String element) {
        Allure.addAttachment("Assert Checkbox is Checked", "text/plain", "Element: " + element);
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        Allure.addAttachment("Assert Checkbox is Unchecked", "text/plain", "Element: " + element);
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(String element) {
        Allure.addAttachment("Assert Checkbox is Editable", "text/plain", "Element: " + element);
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        Allure.addAttachment("Assert Checkbox is Not Editable", "text/plain", "Element: " + element);
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        Allure.addAttachment("Assert Select Element Selected Value", "text/plain", "Element: " + element + "\nValue: " + value);
        this.assertions.assertElementTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        Allure.addAttachment("Assert Select Element Selected Value Doesn't Equal", "text/plain", "Element: " + element + "\nValue: " + value);
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        Allure.addAttachment("Assert Element Text Value", "text/plain", "Element: " + element + "\nValue: " + text);
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        Allure.addAttachment("Assert Element Text Value Not Equal", "text/plain", "Element: " + element + "\nValue: " + text);
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        Allure.addAttachment("Assert Element Value Equal", "text/plain", "Element: " + element + "\nValue: " + value);
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        Allure.addAttachment("Assert Element Value Equal Not Equal", "text/plain", "Element: " + element + "\nValue: " + value);
        this.assertions.assertElementValueNotEqual(element, value);
    }

    @Override
    public void assertPageUi(int height, int width) {
        Allure.addAttachment("Assert Page Screenshot Match Baseline", "text/plain", "Asserting the screenshot of the page matches the baseline");
        this.assertions.assertPageUi(height, width);
    }

    @Override
    public void assertElementUi(String element, int height, int width) {
        Allure.addAttachment("Assert Element Screenshot Match Baseline", "text/plain", "Asserting the screenshot of the element matches the baseline");
        this.assertions.assertElementUi(element, height, width);
    }

    @Override
    public void assertElementStyle(String element, String cssProperty, String cssValue) {
        Allure.addAttachment("Assert Element Style", "text/plain", "Assert element: " + element + " has css property: " + cssProperty + " and css value: " + cssValue);
        this.assertions.assertElementStyle(element, cssProperty, cssValue);
    }

    @Override
    public void assertElementTextContentEqual(String element, String text) {
        Allure.addAttachment("Assert Element Text Content Value", "text/plain", "Element: " + element + "\nText content value: " + text);
        this.assertions.assertElementTextContentEqual(element, text);
    }

    @Override
    public String assertAIResponseSimilarity(String expected, String actual) {
        String result = this.assertions.assertAIResponseSimilarity(expected, actual);
        Allure.addAttachment("Assert AI response similarity", "text/plain", "Actual response: " + actual + "\n\nExpected response: " + expected + "\n\nResult: " + result);
        return null;
    }

    @Override
    public String assertAIResponseSimilarityAR(String expected, String actual) {
        String result = this.assertions.assertAIResponseSimilarityAR(expected, actual);
        Allure.addAttachment("Assert AI response similarity", "text/plain", "Actual response: " + actual + "\n\nExpected response: " + expected + "\n\nResult: " + result);
        return null;
    }

    @Override
    public String assertAIResponseHallucination(List<String> sources, String actual) {
        String result = this.assertions.assertAIResponseHallucination(sources, actual);
        Allure.addAttachment("Assert AI response Hallucination", "text/plain", "Actual response: " + actual + "\n\nResources: " + String.join(" ", sources) + "\n\nResult: " + result);
        return null;
    }


}
