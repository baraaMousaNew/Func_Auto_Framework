package assertions.selenium.decorator;

import assertions.Assertions;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LocateSeleniumDecorator implements Assertions<By> {

    private final Assertions<WebElement> assertions;

    public LocateSeleniumDecorator(Assertions<WebElement> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementIsPresent(webElement);
    }

    @Override
    public void assertElementNotPresent(By element) {
        WebElement webElement = null;

        try{
            webElement = DriverManager.getDriver().findElement(element);
        }catch (NoSuchElementException e){

        }
        this.assertions.assertElementNotPresent(webElement);
    }

    @Override
    public void assertElementVisible(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementVisible(webElement);
    }

    @Override
    public void assertElementVisibleOfOrder(By element, int order) {

    }

    @Override
    public void assertElementInvisibleOfOrder(By element, int order) {

    }

    @Override
    public void assertElementInvisible(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementInvisible(webElement);
    }

    @Override
    public void assertElementIsChecked(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementIsChecked(webElement);
    }

    @Override
    public void assertElementIsUnchecked(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementIsUnchecked(webElement);
    }

    @Override
    public void assertElementIsEditable(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementIsEditable(webElement);
    }

    @Override
    public void assertElementIsNotEditable(By element) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementIsNotEditable(webElement);
    }

    @Override
    public void assertSelectedTextEqual(By element, String value) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertSelectedTextEqual(webElement, value);
    }

    @Override
    public void assertSelectedTextNotEqual(By element, String value) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertSelectedTextNotEqual(webElement, value);
    }

    @Override
    public void assertElementTextEqual(By element, String text) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementTextEqual(webElement, text);
    }

    @Override
    public void assertElementTextNotEqual(By element, String text) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementTextNotEqual(webElement, text);
    }

    @Override
    public void assertElementValueEqual(By element, String value) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementValueEqual(webElement, value);
    }

    @Override
    public void assertElementValueNotEqual(By element, String value) {
        WebElement webElement = DriverManager.getDriver().findElement(element);
        this.assertions.assertElementValueNotEqual(webElement, value);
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
