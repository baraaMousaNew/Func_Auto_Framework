package screenshots;

import com.github.romankh3.image.comparison.ImageComparison;
import com.github.romankh3.image.comparison.model.ImageComparisonResult;
import com.github.romankh3.image.comparison.model.ImageComparisonState;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.ScreenshotAnimations;
import driver.DriverManager;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PlaywrightScreenshots implements Screenshots<Locator>{

    @Override
    public boolean comparePage(Path screenshotPath) {
        try {
            BufferedImage baseline = ImageIO.read(new File(String.valueOf(screenshotPath)));
            Page page = DriverManager.getPage();
            String newScreenshotPath = String.valueOf(screenshotPath).replace("baseline_","new_");
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(newScreenshotPath))
                    .setFullPage(true)
                    .setAnimations(ScreenshotAnimations.DISABLED)
            );
            BufferedImage actualImg = ImageIO.read(new File(newScreenshotPath));
            ImageComparison comparison = new ImageComparison(baseline, actualImg);
            ImageComparisonResult result = comparison.compareImages();

            return result.getImageComparisonState() == ImageComparisonState.MATCH;

        } catch (IOException e) {
            throw new RuntimeException("Failed to compare images", e);
        }
    }

    @Override
    public boolean setBaselinePage(Path screenshotPath) {
        Page page = DriverManager.getPage();
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(screenshotPath)
                .setFullPage(true)
                .setAnimations(ScreenshotAnimations.DISABLED)
        );
        return true;
    }

    @Override
    public boolean compareElement(Locator element, Path screenshotPath) {
        try {
            BufferedImage baseline = ImageIO.read(new File(String.valueOf(screenshotPath)));
            String newScreenshotPath = String.valueOf(screenshotPath).replace("baseline_","new_");
            element.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(newScreenshotPath)));
            BufferedImage actualImg = ImageIO.read(new File(newScreenshotPath));
            ImageComparison comparison = new ImageComparison(baseline, actualImg);
            ImageComparisonResult result = comparison.compareImages();

            return result.getImageComparisonState() == ImageComparisonState.MATCH;

        } catch (IOException e) {
            throw new RuntimeException("Failed to compare images", e);
        }
    }

    @Override
    public boolean setBaselineElement(Locator element, Path screenshotPath) {
        element.screenshot(new Locator.ScreenshotOptions().setPath(screenshotPath));
        return true;
    }
}
