package testcases;

import org.testng.annotations.*;
import org.testng.Assert;
import com.qa.saucedemo.base.TestBase;
import com.qa.saucedemo.pages.Login;
import com.qa.saucedemo.pages.menu;
import com.qa.saucedemo.util.XMLReader;

public class menutest extends TestBase{
     Login login;
     menu Menu;

    public menutest() {
        super();
    }

    @BeforeMethod 
    public void setUp() {
        initialization(); 
        login = new Login();
        Menu = new menu();
    }

    @DataProvider(name = "validusercredential")
    public Object[][] getvaliduser() {
    String path = System.getProperty("user.dir") + "/src/main/resources/data.xml";
    return XMLReader.getXMLData(path, "validusercredential");
    }

    
    @Test(dataProvider = "validusercredential")
    public void verifylink(String user, String pass){

        login.loginToWebsite(user, pass); 
        String previous_tab = driver.getWindowHandle();
        Menu.facebook();
        for (String tab : driver.getWindowHandles()) {
        if (!tab.equals(previous_tab)) {
            driver.switchTo().window(tab);
        }
    }
        String currenturl = driver.getCurrentUrl();
        Assert.assertEquals(currenturl, "https://www.facebook.com/saucelabs", "can't reach the facebook url");
    }
}
