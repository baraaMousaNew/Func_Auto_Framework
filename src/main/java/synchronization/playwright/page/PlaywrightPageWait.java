package synchronization.playwright.page;

import com.microsoft.playwright.options.LoadState;
import driver.DriverManager;
import synchronization.PageWait;

public class PlaywrightPageWait implements PageWait {

    @Override
    public void waitPageFullyLoad() {
        DriverManager.getPage().waitForLoadState(LoadState.LOAD);
        DriverManager.getPage().waitForLoadState(LoadState.DOMCONTENTLOADED);
        DriverManager.getPage().waitForLoadState(LoadState.NETWORKIDLE);
    }
}
