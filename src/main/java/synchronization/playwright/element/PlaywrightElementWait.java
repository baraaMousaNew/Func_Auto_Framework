package synchronization.playwright.element;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.WaitForSelectorState;
import config_resources.config.Platform;
import driver.DriverManager;
import locators.LocatorsContext;
import synchronization.ElementWait;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PlaywrightElementWait implements ElementWait<String, Locator> {

    private final LocatorsContext context;

    public PlaywrightElementWait() {
        this.context = new LocatorsContext();
    }

    @Override
    public Locator waitForElementPresent(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        locatedElement.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED).setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return locatedElement;
    }

    @Override
    public void waitForElementIsNotPresent(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        DriverManager.getPage().locator(locator).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.DETACHED).setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
    }

    @Override
    public boolean waitForFieldBeEmpty(Locator element) {
        assertThat(element).isEmpty(new LocatorAssertions.IsEmptyOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public Locator waitForElementVisible(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        locatedElement.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return locatedElement;
    }

    @Override
    public Locator waitForElementClickable(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        assertThat(locatedElement).isEnabled(new LocatorAssertions.IsEnabledOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return locatedElement;
    }

    @Override
    public Locator waitForElementClickableAlt(Locator element) {
        assertThat(element).isEnabled(new LocatorAssertions.IsEnabledOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return element;
    }

    @Override
    public Locator waitForElementVisibleAlt(Locator element) {
        element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return element;
    }

    @Override
    public boolean waitForElementInvisible(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        locatedElement.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public boolean waitForElementInvisibleAlt(Locator element) {
        element.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public boolean waitForAttributeValueAlt(Locator element, String attributeName, String attributeValue) {
        assertThat(element).hasAttribute(attributeName, attributeValue, new LocatorAssertions.HasAttributeOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public boolean waitForAttributeValue(String element, String attributeName, String attributeValue) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        assertThat(locatedElement).hasAttribute(attributeName, attributeValue, new LocatorAssertions.HasAttributeOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public boolean waitForAttributeValueContainAlt(Locator element, String attributeName, String attributeValue) {
        assertThat(element).hasAttribute(attributeName, Pattern.compile(".*" + Pattern.quote(attributeValue) + ".*"), new LocatorAssertions.HasAttributeOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public boolean waitForAttributeValueContain(String element, String attributeName, String attributeValue) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        assertThat(locatedElement).hasAttribute(attributeName, Pattern.compile(".*" + Pattern.quote(attributeValue) + ".*"), new LocatorAssertions.HasAttributeOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return true;
    }

    @Override
    public Locator waitForElementDisabled(String element) {
        String locator = this.context.getLocatorType(element).playwrightFormat();
        Locator locatedElement = DriverManager.getPage().locator(locator);
        assertThat(locatedElement).isDisabled(new LocatorAssertions.IsDisabledOptions().setTimeout(Platform.PlatformProperties.explicitWaitTimeout));
        return locatedElement;
    }
}
