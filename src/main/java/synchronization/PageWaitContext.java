package synchronization;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import synchronization.playwright.page.PlaywrightPageWait;
import synchronization.selenium.page.*;

import java.util.Objects;

public class PageWaitContext {

    private PageWait pageWait;

    public PageWait getPageWait(){
        if(Objects.isNull(pageWait)){
            pageWait = initializePageWait();
        }
        return pageWait;
    }

    private PageWait initializePageWait(){
        if(Objects.isNull(pageWait) && Objects.equals(DriverManager.getTool(), AutomationToolsEnum.SELENIUM)){
            if(Objects.equals(Platform.PlatformProperties.productFramework, FrameworksEnum.REACT.label)){
                pageWait = new SeleniumReactPageWait();
            } else if (Objects.equals(Platform.PlatformProperties.productFramework, FrameworksEnum.ANGULAR.label)) {
                pageWait = new SeleniumAngularPageWait();
            } else if (Objects.equals(Platform.PlatformProperties.productFramework, FrameworksEnum.NEXT_JS.label)) {
                pageWait = new SeleniumNextJSPageWait();
            }else {
                pageWait = new SeleniumNoPageWait();
            }
        } else if (Objects.isNull(pageWait) && Objects.equals(DriverManager.getTool(), AutomationToolsEnum.PLAYWRIGHT)) {
            pageWait = new PlaywrightPageWait();
        }else {
            throw new UnsupportedOperationException("Unsupported tool value in platform property file");
        }
        return pageWait;
    }
}
