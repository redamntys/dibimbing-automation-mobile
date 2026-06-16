package dibimbing.tests;
import dibimbing.core.BaseTest;
import dibimbing.core.DriverManager;
import dibimbing.pages.LoginPage;
import dibimbing.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTests extends BaseTest {

    @Test(priority = 1, description = "Verify add single product to cart")
    public void testAddProductToCart() {

        //LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        //loginPage.openLoginPage();
        //loginPage.login(config.getProperty("username"), config.getProperty("password"));

        ProductsPage productsPage = new ProductsPage(DriverManager.getDriver());

        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page was not displayed after login");

        productsPage.selectProduct();
        productsPage.addProductToCart();

        Assert.assertEquals(
                productsPage.getCartBadgeCount(), "1", "Cart badge should display 1 after adding product");
    }
}
