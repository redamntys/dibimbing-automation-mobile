package dibimbing.pages;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    public LoginPage(AppiumDriver driver) {
        super(driver);
    }

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement hamburgerMenu;

    @AndroidFindBy(accessibility = "Login Menu Item")
    private WebElement loginMenu;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement usernameField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement passwordField;

    @AndroidFindBy(accessibility = "Tap to login with given credentials")
    private WebElement loginButton;

    @AndroidFindBy(accessibility = "title")
    private WebElement productsPageTitle;

    public void openLoginPage(){
        waitForElementToBeVisible(hamburgerMenu);
        hamburgerMenu.click();
        loginMenu.click();
    }

    public void login (String username, String password){
        waitForElementToBeVisible(usernameField);
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();
    }

    public boolean isUserLoggedInSuccessfully() {
        try {
            waitForElementToBeVisible(productsPageTitle);
            return productsPageTitle.isDisplayed() && productsPageTitle.getText().equals("Products");
        } catch (Exception e) {
            return false;
        }
    }
}
