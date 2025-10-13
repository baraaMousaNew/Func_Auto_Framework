package driver;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import driver.enums.AutomationToolsEnum;
import driver.traffic.PlaywrightCaptureTraffic;
import driver.traffic.SeleniumCaptureTraffic;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.SoftAssertions;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

import java.util.ArrayList;
import java.util.Map;

public class DriverCollection {

    private WebDriver webDriver;
    private Page page;
    private BrowserContext context;
    private RequestSpecification requestSpecification;
    private SoftAssertions softAssertions;
    private Map<String, String> threadVariables;
    private AutomationToolsEnum tool;
    private DevTools devTools;
    private ArrayList<String> apis;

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

    public AutomationToolsEnum getTool() {
        return tool;
    }

    public DevTools getDevTools() {
        return devTools;
    }

    public ArrayList<String> getApis() {
        return apis;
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

    public void setTool(AutomationToolsEnum tool) {
        this.tool = tool;
    }

    public void setDevTools(DevTools devTools) {
        this.devTools = devTools;
    }

    public void setApis(ArrayList<String> apis) {
        this.apis = apis;
    }

    public RequestSpecification getRequestSpecification() {
        return requestSpecification;
    }

    public void setRequestSpecification(RequestSpecification requestSpecification) {
        this.requestSpecification = requestSpecification;
    }
}
