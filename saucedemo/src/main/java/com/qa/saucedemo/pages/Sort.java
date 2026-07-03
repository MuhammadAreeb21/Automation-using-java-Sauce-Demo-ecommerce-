package com.qa.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import com.qa.saucedemo.base.TestBase;
import java.util.*;

public class Sort extends TestBase {

    @FindBy(css = "select[data-test='product-sort-container']")
    private WebElement dropdown;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> priceElements;

    @FindBy(className = "btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "inventory_item_price") 
    private List<WebElement> cartPrices;

    public Sort() {
        PageFactory.initElements(driver, this);
    }
    
    public void filterclick(){
        dropdown.click();
    }

    public void selectSortOption(String text) {
        Select select = new Select(dropdown);
        select.selectByVisibleText(text);
    }

    public List<Double> getPriceList() {
        List<Double> prices = new ArrayList<>();
        for (WebElement element : priceElements) {
            String text = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(text));
        }
        return prices;
    }

    public void addItemsToCart(int count) {
        for (int i = 0; i < count; i++) {
            addToCartButtons.get(i).click();
        }
    }

    public void goToCart() {
        cartIcon.click();
    }

}