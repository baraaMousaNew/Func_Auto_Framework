package screenshots;

import org.openqa.selenium.WebElement;

import java.nio.file.Path;

public class SeleniumScreenshots implements Screenshots<WebElement> {

    @Override
    public boolean comparePage(Path screenshotPath) {
        return false;
    }

    @Override
    public boolean setBaselinePage(Path screenshotPath) {
        return false;
    }

    @Override
    public boolean compareElement(WebElement element, Path screenshotPath) {
        return false;
    }

    @Override
    public boolean setBaselineElement(WebElement element, Path screenshotPath) {
        return false;
    }


}
