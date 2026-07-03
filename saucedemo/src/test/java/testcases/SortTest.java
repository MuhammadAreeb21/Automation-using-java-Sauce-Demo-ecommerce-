package testcases;

import org.testng.annotations.*;
import org.testng.Assert;
import java.util.*;
import com.qa.saucedemo.base.TestBase;
import com.qa.saucedemo.pages.Login;
import com.qa.saucedemo.pages.Sort;
import com.qa.saucedemo.pages.Cart; // Make sure this import exists
import com.qa.saucedemo.util.XMLReader;

public class SortTest extends TestBase {

    Login login;
    Sort sort;
    Cart cart; 

    public SortTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization();
        login = new Login();
        sort = new Sort();
        cart= new Cart(); 
    }

    @DataProvider(name = "sortvalue")
    public Object[][] getSortData() {
        String path = System.getProperty("user.dir") + "/src/main/resources/data.xml";
        return XMLReader.getXMLData(path, "sortvalue"); 
    }

    @Test(dataProvider = "sortvalue")
    public void sortingTest(String user, String pass, String sortValue){

        login.loginToWebsite(user, pass);
        
        sort.filterclick();
        sort.selectSortOption(sortValue);

        List<Double> actualPrices = sort.getPriceList();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices); 

        Assert.assertEquals(actualPrices, expectedPrices, "Prices are not sorted low to high!");

        sort.addItemsToCart(2);
        sort.goToCart();

        int actualRows = cart.getCartRowsCount();
        Assert.assertEquals(actualRows, 2, "Total items in cart mismatch!");

        for (int i = 0; i < actualRows; i++) {
            String qty = cart.getItemQuantity(i);
            String price = cart.getItemPrice(i);
            String name = cart.getItemName(i);
            
            Assert.assertEquals(qty, "1", "Quantity for item " + name + " is not 1");
            Assert.assertFalse(price.isEmpty(), "Price is missing for item " + name);

        }
    } 

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}