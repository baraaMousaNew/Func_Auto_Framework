package assertions.playwright;

import ai_supplementary.ChatbotResponseHallucinationValidator;
import ai_supplementary.ChatbotResponseSimilarityValidatorApache;
import assertions.Assertions;
import auxiliary.Supplements;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import config_resources.config.Platform;
import driver.DriverManager;
import org.testng.Assert;
import screenshots.ScreenshotContext;

import java.util.List;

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
    public void assertElementVisibleOfOrder(Locator element, int order) {
        boolean isInViewport = (boolean) element.nth(order).evaluate(
                "el => {" +
                        "  const rect = el.getBoundingClientRect();" +
                        "  return (" +
                        "    rect.top >= 0 &&" +
                        "    rect.left >= 0 &&" +
                        "    rect.bottom <= window.innerHeight &&" +
                        "    rect.right <= window.innerWidth" +
                        "  );" +
                        "}"
        );
        Assert.assertTrue(isInViewport);
//        Assert.assertTrue(element.nth(order).isVisible());
    }

    @Override
    public void assertElementInvisibleOfOrder(Locator element, int order) {
        boolean isInViewport = (boolean) element.nth(order).evaluate(
                "el => {" +
                        "  const rect = el.getBoundingClientRect();" +
                        "  return (" +
                        "    rect.top >= 0 &&" +
                        "    rect.left >= 0 &&" +
                        "    rect.bottom <= window.innerHeight &&" +
                        "    rect.right <= window.innerWidth" +
                        "  );" +
                        "}"
        );
        Assert.assertFalse(isInViewport);
//        Assert.assertFalse(element.nth(order).isVisible());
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

    @Override
    public void assertPageUi(int height, int width) {
        Page page = DriverManager.getPage();
        String pageTitle = page.title();
        String filename = String.format("%s-%dx%d.png",
                pageTitle,
                width,
                height
        );
        boolean match = new ScreenshotContext(filename).execute();
        Assert.assertTrue(match);
    }

    @Override
    public void assertElementUi(Locator element, int height, int width) {
        String filename = String.format("%s-%dx%d.png",
                Supplements.convertLocatorToCleanString(element.toString()),
                width,
                height
        );
        boolean match = new ScreenshotContext(filename).executeForElement(element);
        Assert.assertTrue(match);
    }

    @Override
    public void assertElementStyle(Locator element, String cssProperty, String cssValue) {
        String elementStyle = (String) element.evaluate("el => window.getComputedStyle(el)." + cssProperty);
        Assert.assertEquals(elementStyle, cssValue);
    }

    @Override
    public void assertElementTextContentEqual(Locator element, String text) {
        Assert.assertEquals(element.textContent(), text);
    }

    @Override
    public String assertAIResponseSimilarity(String expected, String actual) {
        ChatbotResponseSimilarityValidatorApache validator = new ChatbotResponseSimilarityValidatorApache();
        double similarity = validator.calculateENSimilarity(expected, actual);
        Assert.assertTrue(similarity > Platform.PlatformProperties.aiSimilarityThreshold, "Similarity is less than threshold: " + Platform.PlatformProperties.aiSimilarityThreshold + "\nActual:" + similarity);
        return "Similarity is: " + similarity + " and above threshold: " + Platform.PlatformProperties.aiSimilarityThreshold;
    }

    @Override
    public String assertAIResponseSimilarityAR(String expected, String actual) {
        ChatbotResponseSimilarityValidatorApache validator = new ChatbotResponseSimilarityValidatorApache();
        double similarity = validator.calculateARSimilarity(expected, actual);
        Assert.assertTrue(similarity > Platform.PlatformProperties.aiSimilarityThreshold, "Similarity is less than threshold: " + Platform.PlatformProperties.aiSimilarityThreshold + "\nActual:" + similarity);
        return "Similarity is: " + similarity + " and above threshold: " + Platform.PlatformProperties.aiSimilarityThreshold;
    }

    @Override
    public String assertAIResponseHallucination(List<String> sources, String actual) {
        ChatbotResponseHallucinationValidator detector = new ChatbotResponseHallucinationValidator();
//        boolean result = detector.detectHallucination(actual, sources);
        ChatbotResponseHallucinationValidator.HallucinationResult result = detector.detect(actual, sources);
        Assert.assertFalse(result.isHighRisk(), result.getDetailedReport());
        return result.getDetailedReport();
    }
}
