package config_resources.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

import java.time.Duration;
import java.util.List;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources(value={"file:src/main/java/config_resources/Platform.properties"})
public interface Platform extends Config{

    @Key("browser")
    String browser();

    @Key("tool")
    String tool();

    @DefaultValue("30000")
    @Key("scriptTimeoutSeconds")
    int scriptTimeoutSeconds();

    @DefaultValue("10000")
    @Key("setPageLoadTimeout")
    int setPageLoadTimeout();

    @DefaultValue("7000")
    @Key("setImplicitWaitTimeout")
    int setImplicitWaitTimeout();

    @Key("maximized")
    boolean maximized();

    @DefaultValue("6000")
    @Key("explicitWaitTimeout")
    int explicitWaitTimeout();

    @Key("baseUrl")
    String baseUrl();

    @DefaultValue("false")
    @Key("headless")
    boolean headless();

    @Key("productFramework")
    String productFramework();

    @Key("remoteDriverUrl")
    @DefaultValue("http://localhost:4444/wd/hub")
    String remoteDriverUrl();

    @Key("remote")
    boolean remote();

    @Key("remoteBrowsers")
    List<String> remoteBrowsers();

    @Key("localBrowsers")
    List<String> localBrowsers();

    @Key("remotePlaywrightUrl")
    String remotePlaywrightUrl();

    @Key("captureTraffic")
    boolean captureTraffic();

    @Key("apiHost")
    String apiHost();

    @Key("changeDriven")
    boolean changeDriven();

    @Key("useCentralizedLocators")
    boolean useCentralizedLocators();

    @Key("cbtPlatform")
    String cbtPlatform();

    @Key("cbtBrowserVersion")
    String cbtBrowserVersion();

    @Key("lambdaUsername")
    String lambdaUsername();

    @Key("lambdaAccessKey")
    String lambdaAccessKey();

    @Key("remoteEnvironment")
    String remoteEnvironment();

    @Key("projectName")
    String projectName();

    @Key("lambdaGrid")
    String lambdaGrid();

    @Key("lambdaPlaywrightURL")
    String lambdaPlaywrightURL();

    @Key("screenshotsPath")
    String screenshotsPath();

    @Key("aiTestData")
    String aiTestData();

    @Key("aiSimilarityThreshold")
    double aiSimilarityThreshold();

    @Key("aiHallucinationThreshold")
    double aiHallucinationThreshold();


    class PlatformProperties{

        static Platform platform = ConfigFactory.create(Platform.class);

        public static String browser = platform.browser();
        public static String tool = platform.tool();
        public static int scriptTimeoutSeconds = platform.scriptTimeoutSeconds();
        public static int setPageLoadTimeout = platform.setPageLoadTimeout();
        public static int setImplicitWaitTimeout = platform.setImplicitWaitTimeout();
        public static boolean maximized = platform.maximized();
        public static int explicitWaitTimeout = platform.explicitWaitTimeout();
        public static String baseUrl = platform.baseUrl();
        public static boolean headless = platform.headless();
        public static String productFramework = platform.productFramework();
        public static String remoteDriverUrl = platform.remoteDriverUrl();
        public static boolean remote = platform.remote();
        public static List<String> remoteBrowsers = platform.remoteBrowsers();
        public static List<String> localBrowsers = platform.localBrowsers();
        public static String remotePlaywrightUrl = platform.remotePlaywrightUrl();
        public static boolean captureTraffic = platform.captureTraffic();
        public static String apiHost = platform.apiHost();
        public static boolean changeDriven = platform.changeDriven();
        public static boolean useCentralizedLocators = platform.useCentralizedLocators();
        public static String cbtPlatform = platform.cbtPlatform();
        public static String cbtBrowserVersion = platform.cbtBrowserVersion();
        public static String lambdaUsername = platform.lambdaUsername();
        public static String lambdaAccessKey = platform.lambdaAccessKey();
        public static String remoteEnvironment = platform.remoteEnvironment();
        public static String projectName = platform.projectName();
        public static String lambdaGrid = platform.lambdaGrid();
        public static String lambdaPlaywrightURL = platform.lambdaPlaywrightURL();
        public static String screenshotsPath = platform.screenshotsPath();
        public static String aiTestData = platform.aiTestData();
        public static double aiSimilarityThreshold = platform.aiSimilarityThreshold();
        public static double aiHallucinationThreshold = platform.aiHallucinationThreshold();
    }
}