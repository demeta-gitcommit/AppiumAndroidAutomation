package mobil.listeners;

import mobil.config.DriverManager;
import mobil.helpers.ScreenshotHelper;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (DriverManager.hasDriver()) {
            ScreenshotHelper.capture(DriverManager.getDriver(), result.getMethod().getMethodName());
        }
        System.err.println("Failed test: " + result.getName() + " - " + result.getThrowable());
    }
}
