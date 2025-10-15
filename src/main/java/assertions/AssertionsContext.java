package assertions;

import assertions.playwright.PlaywrightAssertions;
import assertions.playwright.decorator.LocatePlaywrightDecorator;
import assertions.playwright.decorator.PreLocatePlaywrightDecorator;
import assertions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import assertions.playwright.decorator.optional.LogPlaywrightDecorator;
import assertions.playwright.decorator.optional.WaitPlaywrightDecorator;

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
            assertions = new LogPlaywrightDecorator(new PreLocatePlaywrightDecorator(new LocatePlaywrightDecorator(new WaitPlaywrightDecorator(new HighlightPlaywrightDecorator(new PlaywrightAssertions())))));
        }
        return assertions;
    }
}
