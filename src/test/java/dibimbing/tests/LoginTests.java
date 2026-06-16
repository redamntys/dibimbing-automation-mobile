package dibimbing.tests;
import dibimbing.core.BaseTest;
import dibimbing.core.DriverManager;
import dibimbing.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(priority = 1, description = "Verify successful login")
    public void testLogin() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.openLoginPage();
        loginPage.login(config.getProperty("username"), config.getProperty("password"));
        Assert.assertTrue(
                loginPage.isUserLoggedInSuccessfully(),
                "Login failed, Products page did not appear"
        );
    }
}
