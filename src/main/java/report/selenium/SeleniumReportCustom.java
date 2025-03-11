package report.selenium;

import driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import report.ReportCustom;

import java.io.File;

public class SeleniumReportCustom implements ReportCustom {

    @Override
    public byte[] takeFullPageScreenshot() {
        return ((TakesScreenshot)DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
    }
}
