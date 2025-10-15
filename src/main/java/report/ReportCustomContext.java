package report;

import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import report.playwright.PlaywrightReportCustom;

import java.util.Objects;

public class ReportCustomContext {

    private ReportCustom reportCustom;

    public ReportCustom getReportCustom(){
        if(Objects.isNull(reportCustom)){
            reportCustom = initializeReportCustom();
        }
        return reportCustom;
    }

    private ReportCustom initializeReportCustom(){
        if(Objects.isNull(reportCustom)){
            reportCustom = new PlaywrightReportCustom();
        }
        return reportCustom;
    }
}
