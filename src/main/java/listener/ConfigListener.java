package listener;

import org.testng.IConfigurationListener;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;

public class ConfigListener implements IConfigurationListener {


    @Override
    public void onConfigurationSuccess(ITestResult tr) {
        IConfigurationListener.super.onConfigurationSuccess(tr);
    }

    @Override
    public void onConfigurationSuccess(ITestResult tr, ITestNGMethod tm) {
        IConfigurationListener.super.onConfigurationSuccess(tr, tm);
    }

    @Override
    public void onConfigurationFailure(ITestResult tr) {
        IConfigurationListener.super.onConfigurationFailure(tr);
    }

    @Override
    public void onConfigurationFailure(ITestResult tr, ITestNGMethod tm) {
        IConfigurationListener.super.onConfigurationFailure(tr, tm);
    }

    @Override
    public void onConfigurationSkip(ITestResult tr) {
        IConfigurationListener.super.onConfigurationSkip(tr);
    }

    @Override
    public void onConfigurationSkip(ITestResult tr, ITestNGMethod tm) {
        IConfigurationListener.super.onConfigurationSkip(tr, tm);
    }

    @Override
    public void beforeConfiguration(ITestResult tr) {
        IConfigurationListener.super.beforeConfiguration(tr);
    }

    @Override
    public void beforeConfiguration(ITestResult tr, ITestNGMethod tm) {
        IConfigurationListener.super.beforeConfiguration(tr, tm);
    }
}
