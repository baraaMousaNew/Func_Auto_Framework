package assertions.selenium;

import assertions.Assertions;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;
import java.util.Objects;

public class SeleniumAssertions implements Assertions<WebElement> {


    @Override
    public void assertElementIsPresent(WebElement element) {
        Assert.assertNotEquals(element, null);
    }

    @Override
    public void assertElementNotPresent(WebElement element) {
        Assert.assertNull(element);
    }

    @Override
    public void assertElementVisible(WebElement element) {
        Assert.assertTrue(element.isDisplayed());
    }

    @Override
    public void assertElementVisibleOfOrder(WebElement element, int order) {

    }

    @Override
    public void assertElementInvisibleOfOrder(WebElement element, int order) {

    }

    @Override
    public void assertElementInvisible(WebElement element) {
        Assert.assertFalse(element.isDisplayed());
    }

    @Override
    public void assertElementIsChecked(WebElement element) {
        Assert.assertTrue(element.isSelected());
    }

    @Override
    public void assertElementIsUnchecked(WebElement element) {
        Assert.assertFalse(element.isSelected());
    }

    @Override
    public void assertElementIsEditable(WebElement element) {
        Assert.assertTrue(element.isEnabled());
    }

    @Override
    public void assertElementIsNotEditable(WebElement element) {
        Assert.assertFalse(element.isEnabled());
    }

    @Override
    public void assertSelectedTextEqual(WebElement element, String value) {
        Select select = new Select(element);
        String text = select.getFirstSelectedOption().getText();
        Assert.assertEquals(text, value);
    }

    @Override
    public void assertSelectedTextNotEqual(WebElement element, String value) {
        Select select = new Select(element);
        String text = select.getFirstSelectedOption().getText();
        Assert.assertNotEquals(text, value);
    }

    @Override
    public void assertElementTextEqual(WebElement element, String text) {
        Assert.assertEquals(element.getText(), text);
    }

    @Override
    public void assertElementTextNotEqual(WebElement element, String text) {
        Assert.assertNotEquals(element.getText(), text);
    }

    @Override
    public void assertElementValueEqual(WebElement element, String value) {
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        String fieldValue = (String) js.executeScript("return arguments[0].value;", element);
        Assert.assertEquals(fieldValue, value);
    }

    @Override
    public void assertElementValueNotEqual(WebElement element, String value) {
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        String fieldValue = (String) js.executeScript("return arguments[0].value;", element);
        Assert.assertNotEquals(fieldValue, value);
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
