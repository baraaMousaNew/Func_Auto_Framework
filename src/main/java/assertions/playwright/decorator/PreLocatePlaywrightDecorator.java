package assertions.playwright.decorator;

import assertions.Assertions;
import com.microsoft.playwright.Page;
import driver.DriverManager;
import locators.LocatorsContext;
import org.openqa.selenium.By;

import java.util.List;

public class PreLocatePlaywrightDecorator implements Assertions<String> {

    private final Assertions<String> assertions;

    private final LocatorsContext context;

    public PreLocatePlaywrightDecorator(Assertions<String> assertions) {
        this.assertions = assertions;
        this.context = new LocatorsContext();
    }

    @Override
    public void assertElementIsPresent(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsPresent(locator);
    }

    @Override
    public void assertElementNotPresent(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementNotPresent(locator);
    }

    @Override
    public void assertElementVisible(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementVisible(locator);
    }

    @Override
    public void assertElementVisibleOfOrder(String element, int order) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementVisibleOfOrder(locator, order);
    }

    @Override
    public void assertElementInvisibleOfOrder(String element, int order) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementInvisibleOfOrder(locator, order);
    }

    @Override
    public void assertElementInvisible(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementInvisible(locator);
    }

    @Override
    public void assertElementIsChecked(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsChecked(locator);
    }

    @Override
    public void assertElementIsUnchecked(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsUnchecked(locator);
    }

    @Override
    public void assertElementIsEditable(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsEditable(locator);
    }

    @Override
    public void assertElementIsNotEditable(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementIsNotEditable(locator);
    }

    @Override
    public void assertSelectedTextEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertSelectedTextEqual(locator,value);
    }

    @Override
    public void assertSelectedTextNotEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertSelectedTextNotEqual(locator, value);
    }

    @Override
    public void assertElementTextEqual(String element, String text) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementTextEqual(locator, text);
    }

    @Override
    public void assertElementTextNotEqual(String element, String text) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementTextNotEqual(locator, text);
    }

    @Override
    public void assertElementValueEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementValueEqual(locator, value);
    }

    @Override
    public void assertElementValueNotEqual(String element, String value) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementValueNotEqual(locator, value);
    }

    @Override
    public void assertPageUi(int height, int width) {
        Page page = DriverManager.getPage();
        if(height > 0 && width >0){
            page.setViewportSize(width, height);
        }
        this.assertions.assertPageUi(height, width);
    }

    @Override
    public void assertElementUi(String element, int height, int width) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementUi(locator, height, width);
    }

    @Override
    public void assertElementStyle(String element, String cssProperty, String cssValue) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementStyle(locator, cssProperty, cssValue);
    }

    @Override
    public void assertElementTextContentEqual(String element, String text) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        this.assertions.assertElementTextContentEqual(locator, text);
    }

    @Override
    public String assertAIResponseSimilarity(String expected, String actual) {
        return this.assertions.assertAIResponseSimilarity(expected, actual);
    }

    @Override
    public String assertAIResponseSimilarityAR(String expected, String actual) {
        return this.assertions.assertAIResponseSimilarityAR(expected, actual);
    }

    @Override
    public String assertAIResponseHallucination(List<String> sources, String actual) {
        return this.assertions.assertAIResponseHallucination(sources, actual);
    }
}
