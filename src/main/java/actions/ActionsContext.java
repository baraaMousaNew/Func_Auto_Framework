package actions;

import actions.playwright.PlaywrightActions;
import actions.playwright.decorator.PreLocatePlaywrightDecorator;
import actions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import actions.playwright.decorator.LocatePlaywrightDecorator;
import actions.playwright.decorator.optional.LogPlaywrightDecorator;
import actions.playwright.decorator.optional.LowlightPlaywrightDecorator;
import actions.selenium.SeleniumActions;
import actions.selenium.decorator.*;
import actions.selenium.decorator.optional.*;
import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import listener.TestListener;

import java.util.Objects;

public class ActionsContext {

    private Actions actions;

    public Actions getActions() {
       if(Objects.isNull(actions)){
           actions = initializeActions();
       }
       return actions;
    }

    private Actions initializeActions(){
        if(Objects.isNull(actions)){
            if(Objects.equals(DriverManager.getTool(), AutomationToolsEnum.SELENIUM)){
                if(!Platform.PlatformProperties.useCentralizedLocators){
                    actions = new LogSeleniumDecorator(new PreByLocateSeleniumDecorator(new WaitBeforeSeleniumDecorator(new LocateSeleniumDecorator(new HighlightSeleniumDecorator(new LowlightSeleniumDecorator(new WaitAfterSeleniumDecorator(new SeleniumActions())))))));
                }else {
                    actions = new ExtractCentralizedLocatorDecorator(new LogSeleniumDecorator(new PreByLocateSeleniumDecorator(new WaitBeforeSeleniumDecorator(new LocateSeleniumDecorator(new HighlightSeleniumDecorator(new LowlightSeleniumDecorator(new WaitAfterSeleniumDecorator(new SeleniumActions()))))))));
                }
            } else if (Objects.equals(DriverManager.getTool(), AutomationToolsEnum.PLAYWRIGHT)) {
                if(!Platform.PlatformProperties.useCentralizedLocators){
                    actions = new LogPlaywrightDecorator(new PreLocatePlaywrightDecorator(new LocatePlaywrightDecorator(new HighlightPlaywrightDecorator(new LowlightPlaywrightDecorator(new PlaywrightActions())))));
                }else{
                    actions = new ExtractCentralizedLocatorDecorator(new LogPlaywrightDecorator(new PreLocatePlaywrightDecorator(new LocatePlaywrightDecorator(new HighlightPlaywrightDecorator(new LowlightPlaywrightDecorator(new PlaywrightActions()))))));
                }
            }else {
                throw new UnsupportedOperationException("Unsupported tool value in platform property file");
            }
        }
        return actions;
    }
}
