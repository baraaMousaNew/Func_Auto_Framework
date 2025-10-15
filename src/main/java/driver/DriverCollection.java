package driver;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.assertj.core.api.SoftAssertions;
import java.util.Map;

public class DriverCollection {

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

    public Page getPage() {
        return page;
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
