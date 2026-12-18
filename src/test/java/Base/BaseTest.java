package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    public static WebDriverWait wait;

    public LoginPage loginPage;
    public InventoryPage inventoryPage;
    public ProductDetailPage productDetailPage;
    public CartPage cartPage;
    public CheckoutInfoPage checkoutInfoPage;
    public CheckoutOverviewPage checkoutOverviewPage;
    public CheckoutCompletePage checkoutCompletePage;

    public final String BASE_URL = "https://www.saucedemo.com/";
    public final String INVENTORY_URL = "https://www.saucedemo.com/inventory.html";
    public final String CART_URL = "https://www.saucedemo.com/cart.html";
    public final String CHECKOUT_STEP_ONE_URL = "https://www.saucedemo.com/checkout-step-one.html";
    public final String CHECKOUT_STEP_TWO_URL = "https://www.saucedemo.com/checkout-step-two.html";
    public final String CHECKOUT_COMPLETE_URL = "https://www.saucedemo.com/checkout-complete.html";

    public final String STANDARD_USER = "standard_user";
    public final String LOCKED_OUT_USER = "locked_out_user";
    public final String INVALID_USER = "invalid_user";
    public final String VALID_PASSWORD = "secret_sauce";
    public final String INVALID_PASSWORD = "wrong_password";

    @BeforeClass
    public void setUp() {
        WebDriverManager.firefoxdriver().setup();
    }

    public void initBrowser() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().to(BASE_URL);

        loginPage = new LoginPage();
        inventoryPage = new InventoryPage();
        productDetailPage = new ProductDetailPage();
        cartPage = new CartPage();
        checkoutInfoPage = new CheckoutInfoPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        checkoutCompletePage = new CheckoutCompletePage();
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void logIn(String username, String password) {
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.clickOnLoginButton();
    }

    public void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}