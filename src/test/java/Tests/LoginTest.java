package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        initBrowser();
    }

    @Test(priority = 1)
    public void userCanLogIn() {
        logIn(STANDARD_USER, VALID_PASSWORD);

        Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL);
        Assert.assertEquals(inventoryPage.pageTitleText(), "Products");
    }

    @Test(priority = 2)
    public void lockedOutUserCannotLogIn() {
        logIn(LOCKED_OUT_USER, VALID_PASSWORD);

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessageText(), "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(priority = 3)
    public void invalidPasswordCannotLogIn() {
        logIn(STANDARD_USER, INVALID_PASSWORD);

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessageText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 4)
    public void invalidUsernameCannotLogIn() {
        logIn(INVALID_USER, VALID_PASSWORD);

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessageText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 5)
    public void emptyFieldsCannotLogIn() {
        logIn("", "");

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessageText(), "Epic sadface: Username is required");
    }

    @Test(priority = 6)
    public void emptyPasswordCannotLogIn() {
        logIn(STANDARD_USER, "");

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessageText(), "Epic sadface: Password is required");
    }

    @Test(priority = 7)
    public void directAccessWithoutLogin() {
        driver.navigate().to(INVENTORY_URL);

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertEquals(loginPage.errorMessageText(), "Epic sadface: You can only access '/inventory.html' when you are logged in.");
    }

    @Test(priority = 8)
    public void userCanLogOut() {
        logIn(STANDARD_USER, VALID_PASSWORD);
        Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL);

        inventoryPage.clickOnBurgerMenuButton();
        inventoryPage.clickOnLogoutLink();

        Assert.assertEquals(driver.getCurrentUrl(), BASE_URL);
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        quitBrowser();
    }
}