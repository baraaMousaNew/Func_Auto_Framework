package report;

import assertions.playwright.PlaywrightAssertions;
import assertions.playwright.decorator.LocatePlaywrightDecorator;
import assertions.playwright.decorator.optional.HighlightPlaywrightDecorator;
import assertions.playwright.decorator.optional.LogPlaywrightDecorator;
import assertions.selenium.SeleniumAssertions;
import assertions.selenium.decorator.LocateSeleniumDecorator;
import assertions.selenium.decorator.optional.HighlightSeleniumDecorator;
import assertions.selenium.decorator.optional.LogSeleniumDecorator;
import assertions.selenium.decorator.optional.LowlightSeleniumDecorator;
import assertions.selenium.decorator.optional.WaitBeforeSeleniumDecorator;
import config_resources.config.Platform;
import driver.enums.AutomationToolsEnum;
import report.playwright.PlaywrightReportCustom;
import report.selenium.SeleniumReportCustom;

import java.util.Objects;

public class ReportCustomContext {

    private static ReportCustom reportCustom;

    public static ReportCustom getReportCustom(){
        if(Objects.isNull(reportCustom)){
            reportCustom = initializeReportCustom();
        }
        return reportCustom;
    }

    private static synchronized ReportCustom initializeReportCustom(){
        if(Objects.isNull(reportCustom)){
            if(Objects.equals(Platform.PlatformProperties.tool, AutomationToolsEnum.SELENIUM.label)){
                reportCustom = new SeleniumReportCustom();
            } else if (Objects.equals(Platform.PlatformProperties.tool, AutomationToolsEnum.PLAYWRIGHT.label)) {
               reportCustom = new PlaywrightReportCustom();
            }else {
                throw new UnsupportedOperationException("Unsupported tool value in platform property file");
            }
        }
        return reportCustom;
    }
}
