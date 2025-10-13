package screenshots;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

public class ScreenshotContext<T> {

    private final Screenshots screenshots;

    private final String screenshotPath;

    public ScreenshotContext(String screenshotPath){
        this.screenshotPath = screenshotPath;
        if(Objects.equals(DriverManager.getTool(), AutomationToolsEnum.SELENIUM)){
            screenshots = new SeleniumScreenshots();
        } else if (Objects.equals(DriverManager.getTool(), AutomationToolsEnum.PLAYWRIGHT)) {
            screenshots = new PlaywrightScreenshots();
        }else{
            throw new UnsupportedOperationException("Unsupported tool value in platform property file");
        }
    }

    public boolean execute(){
        Path filename = Paths.get(Platform.PlatformProperties.screenshotsPath, "baseline_" + this.screenshotPath);
        if (Files.exists(filename)){
            return this.screenshots.comparePage(filename);
        }else {
            return this.screenshots.setBaselinePage(filename);
        }
    }

    public boolean executeForElement(T element){
        Path filename = Paths.get(Platform.PlatformProperties.screenshotsPath, "baseline_" + this.screenshotPath);
        if (Files.exists(filename)){
            return this.screenshots.compareElement(element, filename);
        }else {
            return this.screenshots.setBaselineElement(element, filename);
        }
    }
}
