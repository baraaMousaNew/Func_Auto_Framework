package assertions.playwright;

import assertions.Assertions;
import com.microsoft.playwright.Locator;
import org.testng.Assert;

public class PlaywrightAssertions implements Assertions<Locator> {

    /**
     * Note:
     * Let me break down the key differences:
     *
     * inputValue()
     *
     *
     * Specific to form elements (input, select, textarea)
     * Returns the current value attribute
     * Most useful for getting form input values
     * Example: <input type="text" value="Hello"> → returns "Hello"
     *
     *
     * textContent()
     *
     *
     * Returns ALL text content of an element
     * Includes:
     *
     * Visible text
     * Hidden text
     * Text within child elements
     *
     *
     * Preserves all whitespace
     * Includes text of hidden child elements
     *
     *
     * innerText()
     *
     *
     * Returns only visible text
     * Respects CSS styling
     * Approximates what a user would actually see
     * Ignores hidden elements
     * Accounts for text visibility and styling
     */

    @Override
    public void assertElementIsPresent(Locator element) {
        Assert.assertNotEquals(element, null);
    }

    @Override
    public void assertElementNotPresent(Locator element) {
        Assert.assertNull(element);
    }

    @Override
    public void assertElementVisible(Locator element) {
        Assert.assertTrue(element.isVisible());
    }

    @Override
    public void assertElementInvisible(Locator element) {
        Assert.assertFalse(element.isVisible());
    }

    @Override
    public void assertElementIsChecked(Locator element) {
        Assert.assertTrue(element.isChecked());
    }

    @Override
    public void assertElementIsUnchecked(Locator element) {
        Assert.assertFalse(element.isChecked());
    }

    @Override
    public void assertElementIsEditable(Locator element) {
        Assert.assertTrue(element.isEditable());
    }

    @Override
    public void assertElementIsNotEditable(Locator element) {
        Assert.assertFalse(element.isEditable());
    }

    @Override
    public void assertSelectedTextEqual(Locator element, String value) {
        Assert.assertEquals(element.innerText(), value);
    }

    @Override
    public void assertSelectedTextNotEqual(Locator element, String value) {
        Assert.assertNotEquals(element.innerText(), value);
    }

    @Override
    public void assertElementTextEqual(Locator element, String text) {
        Assert.assertEquals(element.innerText(), text);
    }

    @Override
    public void assertElementTextNotEqual(Locator element, String text) {
        Assert.assertNotEquals(element.innerText(), text);
    }

    @Override
    public void assertElementValueEqual(Locator element, String value) {
        Assert.assertEquals(element.inputValue(), value);
    }

    @Override
    public void assertElementValueNotEqual(Locator element, String value) {
        Assert.assertEquals(element.inputValue(), value);
    }
}
