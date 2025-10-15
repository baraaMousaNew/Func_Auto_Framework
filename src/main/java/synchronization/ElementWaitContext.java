package synchronization;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import synchronization.playwright.element.PlaywrightElementWait;
import synchronization.playwright.page.PlaywrightPageWait;

import java.util.Objects;

public class ElementWaitContext {

    private ElementWait elementWait;

    public ElementWait getElementWait(){
        if(Objects.isNull(elementWait)){
            elementWait = initializeElementWait();
        }
        return elementWait;
    }

    private ElementWait initializeElementWait(){
        elementWait = new PlaywrightElementWait();
        return elementWait;
    }
}
