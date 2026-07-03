package com.qa.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.saucedemo.base.TestBase;

public class Login  extends TestBase {

    @FindBy(id = "user-name") 
    private WebElement usernameField;

    @FindBy(id = "password") 
    private WebElement passwordField;

    @FindBy(id = "login-button") 
    private WebElement loginbtn;

    @FindBy (css = "h3[data-test = 'error']")
    private WebElement error;

    public Login(){
        PageFactory.initElements(driver, this);
    }

    public void typeUsername (String uName){
        usernameField.clear();
        usernameField.sendKeys(uName);
    }

      public void typePassword (String uPassword){
        passwordField.clear();
        passwordField.sendKeys(uPassword);
    }

      public void clickloginbtn (){
        loginbtn.click();
    }

    public void loginToWebsite(String uName, String UPassword){
        typeUsername(uName);
        typePassword(UPassword);
        clickloginbtn();
    }

    public String gettitle(){
        return driver.getTitle();        
    }

    public String geterror(){
        return error.getText();
    }
}