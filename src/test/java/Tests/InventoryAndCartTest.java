package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryAndCartTest extends BaseTest {

    private final String firstName = "Emilija";
    private final String lastName = "Dragicevic";
    private final String postalCode = "37000";

    @BeforeMethod
    public void pageSetUp() {
        initBrowser();
        logIn(STANDARD_USER, VALID_PASSWORD);
    }

    @Test(priority = 1)
    public void allProductsDisplayed() {
        Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL);
        Assert.assertEquals(inventoryPage.pageTitleText(), "Products");
        Assert.assertEquals(inventoryPage.products.size(), 6);
    }

    @Test(priority = 2)
    public void sortByPriceLowToHigh() {
        inventoryPage.selectSortOption("lohi");

        Assert.assertEquals(inventoryPage.firstProductNameText(), "Sauce Labs Onesie");
        Assert.assertEquals(inventoryPage.firstProductPriceText(), "$7.99");
        Assert.assertEquals(inventoryPage.lastProductPriceText(), "$49.99");
    }

    @Test(priority = 3)
    public void addAndRemoveBackpack() {
        inventoryPage.clickOnAddBackpackButton();
        Assert.assertTrue(inventoryPage.isCartBadgeDisplayed());
        Assert.assertEquals(inventoryPage.cartBadgeText(), "1");
        Assert.assertTrue(inventoryPage.removeBackpackButton.isDisplayed());

        inventoryPage.clickOnRemoveBackpackButton();
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed());
        Assert.assertTrue(inventoryPage.addBackpackButton.isDisplayed());
    }

    @Test(priority = 4)
    public void productInCartAndContinueShopping() {
        String expectedProductName = "Sauce Labs Backpack";

        inventoryPage.clickOnAddBackpackButton();
        inventoryPage.clickOnCartLink();

        Assert.assertEquals(driver.getCurrentUrl(), CART_URL);
        Assert.assertEquals(cartPage.pageTitleText(), "Your Cart");
        Assert.assertTrue(cartPage.cartItemName.isDisplayed());
        Assert.assertEquals(cartPage.cartItemNameText(), expectedProductName);

        cartPage.clickOnContinueShoppingButton();

        Assert.assertEquals(driver.getCurrentUrl(), INVENTORY_URL);
        Assert.assertEquals(inventoryPage.pageTitleText(), "Products");
    }

    @Test(priority = 5)
    public void userCanCompleteCheckout() {
        String expectedProductName = "Sauce Labs Backpack";

        inventoryPage.clickOnAddBackpackButton();
        inventoryPage.clickOnCartLink();
        cartPage.clickOnCheckoutButton();

        Assert.assertEquals(driver.getCurrentUrl(), CHECKOUT_STEP_ONE_URL);
        Assert.assertEquals(checkoutInfoPage.pageTitleText(), "Checkout: Your Information");

        checkoutInfoPage.inputFirstName(firstName);
        checkoutInfoPage.inputLastName(lastName);
        checkoutInfoPage.inputPostalCode(postalCode);
        checkoutInfoPage.clickOnContinueButton();

        Assert.assertEquals(driver.getCurrentUrl(), CHECKOUT_STEP_TWO_URL);
        Assert.assertEquals(checkoutOverviewPage.pageTitleText(), "Checkout: Overview");
        Assert.assertEquals(checkoutOverviewPage.itemNameText(), expectedProductName);

        checkoutOverviewPage.clickOnFinishButton();

        Assert.assertEquals(driver.getCurrentUrl(), CHECKOUT_COMPLETE_URL);
        Assert.assertEquals(checkoutCompletePage.pageTitleText(), "Checkout: Complete!");
        Assert.assertTrue(checkoutCompletePage.completeHeader.isDisplayed());
        Assert.assertEquals(checkoutCompletePage.completeHeaderText(), "Thank you for your order!");
    }

    // Fails until BUG REPORT #1 is fixed
    @Test(priority = 6)
    public void emptyCartCannotProceedToCheckout() {
        inventoryPage.clickOnCartLink();
        cartPage.clickOnCheckoutButton();

        Assert.assertEquals(driver.getCurrentUrl(), CART_URL);
    }

    @AfterMethod
    public void tearDown() {
        quitBrowser();
    }
}