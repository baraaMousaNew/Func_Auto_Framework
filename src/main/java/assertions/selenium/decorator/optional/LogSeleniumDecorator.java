package assertions.selenium.decorator.optional;

import assertions.Assertions;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LogSeleniumDecorator implements Assertions<By> {

    private final Assertions<By> assertions;

    public LogSeleniumDecorator(Assertions<By> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(By element) {
        Allure.addAttachment("Assert Element Present", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(By element) {
        Allure.addAttachment("Assert Element Not Present", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(By element) {
        Allure.addAttachment("Assert Element is Visible", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementVisible(element);
    }

    @Override
    public void assertElementInvisible(By element) {
        Allure.addAttachment("Assert Element is Invisible", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementInvisible(element);
    }

    @Override
    public void assertElementIsChecked(By element) {
        Allure.addAttachment("Assert Checkbox is Checked", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(By element) {
        Allure.addAttachment("Assert Checkbox is Unchecked", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(By element) {
        Allure.addAttachment("Assert Checkbox is Editable", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(By element) {
        Allure.addAttachment("Assert Checkbox is Not Editable", "text/plain", "Element: " + element.toString());
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(By element, String value) {
        Allure.addAttachment("Assert Select Element Selected Value", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertElementTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(By element, String value) {
        Allure.addAttachment("Assert Select Element Selected Value Doesn't Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertSelectedTextNotEqual(element, value);
    }

    @Override
    public void assertElementTextEqual(By element, String text) {
        Allure.addAttachment("Assert Element Text Value", "text/plain", "Element: " + element.toString() + "\nValue: " + text);
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(By element, String text) {
        Allure.addAttachment("Assert Element Text Value Not Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + text);
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(By element, String value) {
        Allure.addAttachment("Assert Element Value Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(By element, String value) {
        Allure.addAttachment("Assert Element Value Equal Not Equal", "text/plain", "Element: " + element.toString() + "\nValue: " + value);
        this.assertions.assertElementValueNotEqual(element, value);
    }
}
