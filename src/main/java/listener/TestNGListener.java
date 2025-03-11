package listener;

import config_resources.config.Platform;
import driver.DriverManager;
import driver.enums.AutomationToolsEnum;
import io.qameta.allure.Allure;
import org.testng.*;
import report.ReportCustomContext;

import java.io.ByteArrayInputStream;

public class TestNGListener implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        ISuiteListener.super.onStart(suite);
    }

    @Override
    public void onFinish(ITestContext context) {
        ITestListener.super.onFinish(context);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        byte [] screenshot = ReportCustomContext.getReportCustom().takeFullPageScreenshot();
        Allure.addAttachment("Test Failure Screenshot", new ByteArrayInputStream(screenshot));
//        ITestListener.super.onTestFailure(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ITestListener.super.onTestSuccess(result);
    }

    @Override
    public void onTestStart(ITestResult result) {
        AutomationToolsEnum toolEnum;
        try {
            toolEnum = AutomationToolsEnum.valueOf(Platform.PlatformProperties.tool);
        }catch (Exception e){
            throw new RuntimeException("Cannot Extract AutomationToolsEnum value from platform property (tool)");
        }
        DriverManager.setDriver(toolEnum);
    }

    @Override
    public void onFinish(ISuite suite) {
        ISuiteListener.super.onFinish(suite);
    }
}
