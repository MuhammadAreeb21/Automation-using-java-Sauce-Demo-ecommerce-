package com.qa.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.saucedemo.base.TestBase;

public class menu extends TestBase {

    // @FindBy(id = "react-burger-menu-btn")
    // private WebElement hamburger;

    // @FindBy(className = "bm-item menu-item")
    // private WebElement about;

    @FindBy(className = "social_facebook")
    private WebElement sociallink;

    public menu() {
      PageFactory.initElements(driver, this);
    } 

    public void facebook(){
        sociallink.click();
    }

    // public void menu_hamburger(){
    //     hamburger.click();
    // }

    // public void about(){
    //     about.click();
    // }
}
