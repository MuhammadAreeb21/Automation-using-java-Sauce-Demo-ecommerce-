package com.qa.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.saucedemo.base.TestBase;
import java.util.List;

public class Cart extends TestBase {

    @FindBy(className = "cart_item")
    private List<WebElement> cartRows;

    @FindBy(className = "cart_quantity")
    private List<WebElement> itemQuantities;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPrices;

    public Cart() {
        PageFactory.initElements(driver, this);
    }

    public int getCartRowsCount() {
        return cartRows.size();
    }

    public String getItemQuantity(int index) {
        return itemQuantities.get(index).getText();
    }

    public String getItemName(int index) {
        return itemNames.get(index).getText();
    }

    public String getItemPrice(int index) {
        return itemPrices.get(index).getText();
    }
}