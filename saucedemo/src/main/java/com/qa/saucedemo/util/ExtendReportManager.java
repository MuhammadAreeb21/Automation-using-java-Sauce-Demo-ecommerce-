package com.qa.saucedemo.util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.io.File;

public class ExtendReportManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
            
            File file = new File(System.getProperty("user.dir") + "/reports");
            if (!file.exists()) {
                file.mkdir();
            }

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("QA Automation Report");
            sparkReporter.config().setReportName("SauceDemo Test Results");
            sparkReporter.config().setEncoding("utf-8");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            
            extent.setSystemInfo("Tester", "Muhammad Areeb Iqbal");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome/Firefox/Edge"); 
        }
        return extent;
    }
}
