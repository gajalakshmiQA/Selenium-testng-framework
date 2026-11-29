package com.qa.framework.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.qa.framework.driver.DriverFactory;
import com.qa.framework.reports.ExtentManager;
import com.qa.framework.utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Arrays;

/** Hooks TestNG results into the Extent report and captures a screenshot on failure. */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        if (result.getParameters().length > 0) {
            name += " " + Arrays.toString(result.getParameters());
        }
        ExtentTest test = ExtentManager.getExtent().createTest(name, result.getMethod().getDescription());
        ExtentManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentManager.getTest();
        test.fail(result.getThrowable());
        if (DriverFactory.getDriver() != null) {
            String base64 = ScreenshotUtils.asBase64(DriverFactory.getDriver());
            test.addScreenCaptureFromBase64String(base64, "Failure screenshot");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.getTest().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getExtent().flush();
    }
}
