import com.saucedemo.base.BaseTest;
import com.saucedemo.config.ConfigLoader;
import com.saucedemo.config.Credentials;
import com.saucedemo.po.LoginPage;
import com.saucedemo.po.ProductsPage;
import com.saucedemo.utils.WaitUtil;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class LoginTests extends BaseTest {

    private LoginPage loginPage = new LoginPage();
    private Credentials creds = ConfigLoader.getCredentials("standard_user");

    @Test
    public void loginNoUserNoPass() {
        loginPage.clickLogin();
        assertTrue(loginPage.containsUsernameErrorIcon());
        assertTrue(loginPage.containsPasswordErrorIcon());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");

        loginPage.clickCloseErrMsg();
        assertFalse(loginPage.containsUsernameErrorIcon());
        assertFalse(loginPage.containsPasswordErrorIcon());
        assertFalse(loginPage.containsErrorMessage());
    }

    @Test
    public void loginValidUserNoPass() {
        loginPage.typeUsername(creds.getUsername()).clickLogin();
        assertTrue(loginPage.containsUsernameErrorIcon());
        assertTrue(loginPage.containsPasswordErrorIcon());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
    }

    @Test
    public void loginNoUserValidPass() {
        loginPage.typePassword(creds.getPassword()).clickLogin();
        assertTrue(loginPage.containsUsernameErrorIcon());
        assertTrue(loginPage.containsPasswordErrorIcon());
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
    }

    @Test
    public void loginInvalidUserValidPass() {
        loginPage.typeUsername("nope").typePassword(creds.getPassword()).clickLogin();
        assertTrue(loginPage.containsUsernameErrorIcon());
        assertTrue(loginPage.containsPasswordErrorIcon());
        assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void loginValidUserInvalidPass() {
        loginPage.typePassword(creds.getUsername()).typePassword("nopenope").clickLogin();
        assertTrue(loginPage.containsUsernameErrorIcon());
        assertTrue(loginPage.containsPasswordErrorIcon());
        assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username is required");
    }

    @Test
    public void loginLockedOutUser() {
        loginPage.loginWithJsonCredentials("locked_user");
        assertTrue(loginPage.containsUsernameErrorIcon());
        assertTrue(loginPage.containsPasswordErrorIcon());
        assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test
    public void refreshAfterInvalidLogin() {
        loginValidUserNoPass();
        WaitUtil.refreshPage();
        assertFalse(loginPage.containsUsernameErrorIcon());
        assertFalse(loginPage.containsPasswordErrorIcon());
        assertFalse(loginPage.containsErrorMessage());
    }

    @Test
    public void loginValidUserValidPass() {
        loginPage.loginWithJsonCredentials();
        ProductsPage productsPage = new ProductsPage();
        assertEquals(productsPage.getTitlePage(), "Products");
        assertEquals(productsPage.getCountOfProducts(), 6);
    }

    @Test
    public void loginThenLogout() {
        loginPage.loginWithJsonCredentials();
        new ProductsPage().header.clickBurger().clickLogout();
        assertFalse(loginPage.containsUsernameErrorIcon());
        assertFalse(loginPage.containsPasswordErrorIcon());
        assertFalse(loginPage.containsErrorMessage());
    }
}
