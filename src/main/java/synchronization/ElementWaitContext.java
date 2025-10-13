package synchronization;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import synchronization.playwright.element.PlaywrightElementWait;
import synchronization.playwright.page.PlaywrightPageWait;
import synchronization.selenium.element.SeleniumElementWait;
import synchronization.selenium.page.*;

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
        if(Objects.isNull(elementWait) && Objects.equals(DriverManager.getTool(), AutomationToolsEnum.SELENIUM)){
            elementWait = new SeleniumElementWait();
        } else if (Objects.isNull(elementWait) && Objects.equals(DriverManager.getTool(), AutomationToolsEnum.PLAYWRIGHT)) {
            elementWait = new PlaywrightElementWait();
        }else {
            throw new UnsupportedOperationException("Unsupported tool value in platform property file");
        }
        return elementWait;
    }
}
