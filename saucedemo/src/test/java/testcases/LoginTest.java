package testcases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import com.qa.saucedemo.base.TestBase;
import com.qa.saucedemo.pages.Login;
//import com.qa.saucedemo.util.DBConnect;
import org.testng.annotations.Listeners;
import com.qa.saucedemo.util.XMLReader;

@Listeners(com.qa.saucedemo.util.Listener.class)
public class LoginTest extends TestBase {
    
    Login login;

    public LoginTest() {
        super();
    }

    @BeforeMethod 
    public void setUp() {
        initialization(); 
        login = new Login();
    }

    // @DataProvider(name = "getDatabaseUsers")
    // public Object[][] getTestData() {
    //     return DBConnect.getLoginData(); 
    // }

    @DataProvider(name = "validusercredential")
    public Object[][] getvaliduser() {
    String path = System.getProperty("user.dir") + "/src/main/resources/data.xml";
    return XMLReader.getXMLData(path, "validusercredential");
    }
    
    @DataProvider(name = "invalidusercredential")
    public Object[][] getinvaliduser() {
    String path = System.getProperty("user.dir") + "/src/main/resources/data.xml";
    return XMLReader.getXMLData(path, "invalidusercredential");
    }

    @Test(dataProvider = "validusercredential")
    public void validLoginTest(String user, String pass) {
        System.out.println("Testing with User: " + user);

        login.loginToWebsite(user, pass); 
        
        String actual = login.gettitle();
        Assert.assertEquals(actual, "Swag Labs", "Login failed for user: " + user);
    }

    @Test(dataProvider = "invalidusercredential")
    public void invalidloginTest(String user, String pass) {
        System.out.println("Testing with User: " + user);

        login.loginToWebsite(user, pass); 
        
        String actual = login.geterror();
        Assert.assertEquals(actual, "Epic sadface: Username and password do not match any user in this service", "Login failed for user: " + user);
    }

    @AfterMethod 
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}    

