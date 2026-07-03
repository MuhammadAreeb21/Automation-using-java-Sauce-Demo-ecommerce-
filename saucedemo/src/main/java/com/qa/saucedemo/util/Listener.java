package com.qa.saucedemo.util;

import java.io.IOException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qa.saucedemo.base.TestBase;

public class Listener extends TestBase implements ITestListener {
    
    ExtentReports extent = ExtendReportManager.getInstance();

    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); 

    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test Passed: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable()); 
        
        try {
            String testMethodName = result.getMethod().getMethodName();
            String filePath = getScreenshot(testMethodName);
            
            extentTest.get().addScreenCaptureFromPath(filePath, testMethodName);
            
        } catch (IOException e) {
            extentTest.get().fail("Test failed but could not capture screenshot: " + e.getMessage());
        }
    }

    public void onTestSkipped(ITestResult result) {
        extentTest.get().log(Status.SKIP, "Test Skipped");
    }

    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush(); 
        }
    }
}
