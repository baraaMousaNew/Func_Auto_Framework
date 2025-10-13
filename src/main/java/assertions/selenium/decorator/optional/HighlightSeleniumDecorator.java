package assertions.selenium.decorator.optional;

import assertions.Assertions;
import auxiliary.Colors;
import auxiliary.StaticHelper;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HighlightSeleniumDecorator implements Assertions<WebElement> {


    private final Assertions<WebElement> assertions;

    public HighlightSeleniumDecorator(Assertions<WebElement> assertions) {
        this.assertions = assertions;
    }

    @Override
    public void assertElementIsPresent(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementIsPresent(element);
    }

    @Override
    public void assertElementNotPresent(WebElement element) {
        this.assertions.assertElementNotPresent(element);
    }

    @Override
    public void assertElementVisible(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementVisible(element);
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
    }

    @Override
    public void assertElementIsChecked(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementIsChecked(element);
    }

    @Override
    public void assertElementIsUnchecked(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementIsUnchecked(element);
    }

    @Override
    public void assertElementIsEditable(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementIsEditable(element);
    }

    @Override
    public void assertElementIsNotEditable(WebElement element) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementIsNotEditable(element);
    }

    @Override
    public void assertSelectedTextEqual(WebElement element, String value) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertSelectedTextEqual(element, value);
    }

    @Override
    public void assertSelectedTextNotEqual(WebElement element, String value) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertSelectedTextNotEqual(element,value);
    }

    @Override
    public void assertElementTextEqual(WebElement element, String text) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementTextEqual(element, text);
    }

    @Override
    public void assertElementTextNotEqual(WebElement element, String text) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementTextNotEqual(element, text);
    }

    @Override
    public void assertElementValueEqual(WebElement element, String value) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementValueEqual(element, value);
    }

    @Override
    public void assertElementValueNotEqual(WebElement element, String value) {
        StaticHelper.seleniumHighlight(element, Colors.BLUE);
        this.assertions.assertElementValueNotEqual(element, value);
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
