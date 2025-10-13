package assertions;

import actions.playwright.PlaywrightActions;
import actions.playwright.decorator.optional.LowlightPlaywrightDecorator;
import assertions.playwright.PlaywrightAssertions;
import assertions.playwright.decorator.LocatePlaywrightDecorator;
import assertions.playwright.decorator.PreLocatePlaywrightDecorator;
import assertions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import assertions.playwright.decorator.optional.LogPlaywrightDecorator;
import assertions.playwright.decorator.optional.WaitPlaywrightDecorator;
import assertions.selenium.SeleniumAssertions;
import assertions.selenium.decorator.LocateSeleniumDecorator;
import assertions.selenium.decorator.PreByLocateSeleniumDecorator;
import assertions.selenium.decorator.optional.HighlightSeleniumDecorator;
import assertions.selenium.decorator.optional.LogSeleniumDecorator;
import assertions.selenium.decorator.optional.LowlightSeleniumDecorator;
import assertions.selenium.decorator.optional.WaitBeforeSeleniumDecorator;
import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import listener.TestListener;

import java.util.Objects;

public class AssertionsContext {

    private Assertions assertions;

    public Assertions getAssertions(){
        if(Objects.isNull(assertions)){
            assertions = initializeAssertions();
        }
        return assertions;
    }

    private Assertions initializeAssertions(){
        if(Objects.isNull(assertions)){
            if(Objects.equals(DriverManager.getTool(), AutomationToolsEnum.SELENIUM)){
                if(!Platform.PlatformProperties.useCentralizedLocators){
                    assertions = new LogSeleniumDecorator(new PreByLocateSeleniumDecorator(new WaitBeforeSeleniumDecorator(new LocateSeleniumDecorator(new HighlightSeleniumDecorator(new LowlightSeleniumDecorator(new SeleniumAssertions()))))));
                }else{
                    assertions = new ExtractCentralizedLocatorDecorator(new LogSeleniumDecorator(new PreByLocateSeleniumDecorator(new WaitBeforeSeleniumDecorator(new LocateSeleniumDecorator(new HighlightSeleniumDecorator(new LowlightSeleniumDecorator(new SeleniumAssertions())))))));
                }
            } else if (Objects.equals(DriverManager.getTool(), AutomationToolsEnum.PLAYWRIGHT)) {
                if(!Platform.PlatformProperties.useCentralizedLocators){
                    assertions = new LogPlaywrightDecorator(new PreLocatePlaywrightDecorator(new LocatePlaywrightDecorator(new WaitPlaywrightDecorator(new HighlightPlaywrightDecorator(new PlaywrightAssertions())))));
                }else {
                    assertions = new ExtractCentralizedLocatorDecorator(new LogPlaywrightDecorator(new PreLocatePlaywrightDecorator(new LocatePlaywrightDecorator(new WaitPlaywrightDecorator(new HighlightPlaywrightDecorator(new PlaywrightAssertions()))))));
                }
            }else {
                throw new UnsupportedOperationException("Unsupported tool value in platform property file");
            }
        }
        return assertions;
    }
}
