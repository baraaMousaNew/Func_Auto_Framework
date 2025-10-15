package actions;

import actions.playwright.PlaywrightActions;
import actions.playwright.decorator.PreLocatePlaywrightDecorator;
import actions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import actions.playwright.decorator.LocatePlaywrightDecorator;
import actions.playwright.decorator.optional.LogPlaywrightDecorator;
import actions.playwright.decorator.optional.LowlightPlaywrightDecorator;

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
        if(Objects.isNull(actions)) {
            actions = new LogPlaywrightDecorator(new PreLocatePlaywrightDecorator(new LocatePlaywrightDecorator(new HighlightPlaywrightDecorator(new LowlightPlaywrightDecorator(new PlaywrightActions())))));
        }
        return actions;
    }

}

