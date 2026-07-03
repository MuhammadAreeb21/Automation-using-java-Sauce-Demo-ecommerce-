package com.qa.saucedemo.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.time.Duration;
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestBase {

    public static WebDriver driver;
    public static Properties prop;

    public TestBase(){
        try{
            prop = new Properties();
            FileInputStream ip =  new FileInputStream("src/main/resources/config.properties");
            prop.load(ip);
        }
        catch(IOException e){
            System.out.println("Config file path is not match");
        }
    }

    public static void initialization(){
        String browserName = prop.getProperty("browser");
        
        if(browserName.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")){
            driver = new EdgeDriver();
        }
        else{
            System.out.println(browserName + " is not set in testing environment. Default browser is chrome");
            driver = new ChromeDriver();
        }
        
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        int waittimeout = 10;

        try {
           waittimeout = Integer.parseInt(prop.getProperty("timeout"));
        } catch (NumberFormatException e) {
            System.out.println("Config timeout invalid, using default: 10");
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waittimeout));

        driver.get(prop.getProperty("url"));
    }

    public String getScreenshot(String testCaseName) throws IOException {
    TakesScreenshot ts = (TakesScreenshot) driver;
    File source = ts.getScreenshotAs(OutputType.FILE);
    String destinationFile = System.getProperty("user.dir") + "/images/" + testCaseName + "_" + System.currentTimeMillis() + ".png";
    FileUtils.copyFile(source, new File(destinationFile));
    return destinationFile;
}
}

