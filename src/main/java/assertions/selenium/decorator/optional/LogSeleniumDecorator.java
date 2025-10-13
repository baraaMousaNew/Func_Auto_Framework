package assertions.selenium.decorator.optional;

import assertions.Assertions;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LogSeleniumDecorator implements Assertions<String> {

    private final Assertions<String> assertions;

    public LogSeleniumDecorator(Assertions<String> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(String element) {
        Allure.addAttachment("Assert Element Present", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(String element) {
        Allure.addAttachment("Assert Element Not Present", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(String element) {
        Allure.addAttachment("Assert Element is Visible", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementVisibleOfOrder(String element, int order) {

    }

    @Override
    public void assertElementInvisibleOfOrder(String element, int order) {

    }

    @Override
    public void assertElementInvisible(String element) {
        Allure.addAttachment("Assert Element is Invisible", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(String element) {
        Allure.addAttachment("Assert Checkbox is Checked", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        Allure.addAttachment("Assert Checkbox is Unchecked", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(String element) {
        Allure.addAttachment("Assert Checkbox is Editable", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        Allure.addAttachment("Assert Checkbox is Not Editable", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        Allure.addAttachment("Assert Select Element Selected Value", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertElementTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        Allure.addAttachment("Assert Select Element Selected Value Doesn't Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        Allure.addAttachment("Assert Element Text Value", "text/plain", "Element: " + element.toString() + "\nValue: " + text);
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        Allure.addAttachment("Assert Element Text Value Not Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + text);
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        Allure.addAttachment("Assert Element Value Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        Allure.addAttachment("Assert Element Value Equal Not Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertElementValueNotEqual(element, value);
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
