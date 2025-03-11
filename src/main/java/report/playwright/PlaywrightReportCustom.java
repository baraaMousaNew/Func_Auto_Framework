package report.playwright;

import driver.DriverManager;
import report.ReportCustom;

public class PlaywrightReportCustom implements ReportCustom {

    @Override
    public byte[] takeFullPageScreenshot() {
        return DriverManager.getPage().screenshot();
    }
}
