package synchronization;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import synchronization.playwright.page.PlaywrightPageWait;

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
        pageWait = new PlaywrightPageWait();
        return pageWait;
    }
}
