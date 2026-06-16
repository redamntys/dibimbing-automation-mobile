package dibimbing.pages;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ProductsPage extends BasePage{
    public ProductsPage(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "title")
    private WebElement productsPageTitle;

    @AndroidFindBy(accessibility = "Tap to add product to cart")
    private WebElement addToCartButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement cartBadge;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productName2;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Product Image'])[1]")
    private WebElement firstProductImage;

    public void selectProduct(){
        firstProductImage.click();
    }

    public boolean isProductsPageDisplayed() {
        waitForElementToBeVisible(productsPageTitle);
        return "Products".equals(productsPageTitle.getText());
    }

    public void addProductToCart() {
        waitForElementToBeVisible(addToCartButton);
        addToCartButton.click();
    }

    public String getCartBadgeCount() {
        waitForElementToBeVisible(cartBadge);
        return cartBadge.getText();
    }
}
