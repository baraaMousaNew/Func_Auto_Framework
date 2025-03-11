package assertions;

import actions.playwright.PlaywrightActions;
import actions.playwright.decorator.optional.LowlightPlaywrightDecorator;
import assertions.playwright.PlaywrightAssertions;
import assertions.playwright.decorator.LocatePlaywrightDecorator;
import assertions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import assertions.playwright.decorator.optional.LogPlaywrightDecorator;
import assertions.selenium.SeleniumAssertions;
import assertions.selenium.decorator.LocateSeleniumDecorator;
import assertions.selenium.decorator.optional.HighlightSeleniumDecorator;
import assertions.selenium.decorator.optional.LogSeleniumDecorator;
import assertions.selenium.decorator.optional.LowlightSeleniumDecorator;
import assertions.selenium.decorator.optional.WaitBeforeSeleniumDecorator;
import config_resources.config.Platform;
import driver.enums.AutomationToolsEnum;

import java.util.Objects;

public class AssertionsContext {

    private static Assertions assertions;

    public static Assertions getAssertions(){
        if(Objects.isNull(assertions)){
            assertions = initializeAssertions();
        }
        return assertions;
    }

    private static synchronized Assertions initializeAssertions(){
        if(Objects.isNull(assertions)){
            if(Objects.equals(Platform.PlatformProperties.tool, AutomationToolsEnum.SELENIUM.label)){
                assertions = new LogSeleniumDecorator(new WaitBeforeSeleniumDecorator(new LocateSeleniumDecorator(new HighlightSeleniumDecorator(new LowlightSeleniumDecorator(new SeleniumAssertions())))));
            } else if (Objects.equals(Platform.PlatformProperties.tool, AutomationToolsEnum.PLAYWRIGHT.label)) {
                assertions = new LogPlaywrightDecorator(new LocatePlaywrightDecorator(new HighlightPlaywrightDecorator(new PlaywrightAssertions())));
            }else {
                throw new UnsupportedOperationException("Unsupported tool value in platform property file");
            }
        }
        return assertions;
    }
}
