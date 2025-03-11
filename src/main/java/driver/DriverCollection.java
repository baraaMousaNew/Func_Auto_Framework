package driver;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class DriverCollection {

    private WebDriver webDriver;
    private Page page;
    private BrowserContext context;
    private SoftAssertions softAssertions;
    private Map<String, String> threadVariables;

    public Map<String, String> getThreadVariables() {
        return threadVariables;
    }

    public void setThreadVariables(Map<String, String> threadVariables) {
        this.threadVariables = threadVariables;
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }

    public Page getPage() {
        return page;
    }

    public void setWebDriver(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public SoftAssertions getSoftAssertions() {
        return softAssertions;
    }

    public void setSoftAssertions(SoftAssertions softAssertions) {
        this.softAssertions = softAssertions;
    }

    public void setPage(Page page) {
        this.page = page;
    }


    public BrowserContext getContext() {
        return context;
    }

    public void setContext(BrowserContext context) {
        this.context = context;
    }
}
