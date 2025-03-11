package actions;

import actions.playwright.PlaywrightActions;
import actions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import actions.playwright.decorator.LocatePlaywrightDecorator;
import actions.playwright.decorator.optional.LogPlaywrightDecorator;
import actions.playwright.decorator.optional.LowlightPlaywrightDecorator;
import actions.selenium.SeleniumActions;
import actions.selenium.decorator.*;
import actions.selenium.decorator.optional.*;
import config_resources.config.Platform;
import driver.enums.AutomationToolsEnum;

import java.util.Objects;

public class ActionsContext {

    private static Actions actions;

    public static Actions getActions() {
       if(Objects.isNull(actions)){
           actions = initializeActions();
       }
       return actions;
    }

    private static synchronized Actions initializeActions(){
        if(Objects.isNull(actions)){
            if(Objects.equals(Platform.PlatformProperties.tool, AutomationToolsEnum.SELENIUM.label)){
                actions = new LogSeleniumDecorator(new WaitBeforeSeleniumDecorator(new LocateSeleniumDecorator(new HighlightSeleniumDecorator(new LowlightSeleniumDecorator(new WaitAfterSeleniumDecorator(new SeleniumActions()))))));
            } else if (Objects.equals(Platform.PlatformProperties.tool, AutomationToolsEnum.PLAYWRIGHT.label)) {
                actions = new LogPlaywrightDecorator(new LocatePlaywrightDecorator(new HighlightPlaywrightDecorator(new LowlightPlaywrightDecorator(new PlaywrightActions()))));
            }else {
                throw new UnsupportedOperationException("Unsupported tool value in platform property file");
            }
        }
        return actions;
    }
}
