package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage extends BaseTest {

    public InventoryPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(id = "react-burger-menu-btn")
    public WebElement burgerMenuButton;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutLink;

    @FindBy(className = "inventory_item")
    public List<WebElement> products;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    public List<WebElement> productPrices;

    @FindBy(linkText = "Sauce Labs Backpack")
    public WebElement backpackLink;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addBackpackButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    public WebElement removeBackpackButton;

    @FindBy(className = "shopping_cart_badge")
    public WebElement cartBadge;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartLink;

    @FindBy(className = "product_sort_container")
    public WebElement sortDropdown;


    public String pageTitleText() {
        return pageTitle.getText();
    }

    public void clickOnBurgerMenuButton() {
        burgerMenuButton.click();
    }

    public void clickOnLogoutLink() {
        waitForClickable(logoutLink);
        logoutLink.click();
    }

    public void clickOnBackpackLink() {
        backpackLink.click();
    }

    public void clickOnAddBackpackButton() {
        addBackpackButton.click();
    }

    public void clickOnRemoveBackpackButton() {
        removeBackpackButton.click();
    }

    public void clickOnCartLink() {
        cartLink.click();
    }

    public String cartBadgeText() {
        return cartBadge.getText();
    }

    public boolean isCartBadgeDisplayed() {
        List<WebElement> badges = driver.findElements(By.className("shopping_cart_badge"));
        return !badges.isEmpty() && badges.get(0).isDisplayed();
    }

    public void selectSortOption(String value) {
        Select select = new Select(sortDropdown);
        select.selectByValue(value);
    }

    public String firstProductNameText() {
        return productNames.get(0).getText();
    }

    public String firstProductPriceText() {
        return productPrices.get(0).getText();
    }

    public String lastProductPriceText() {
        return productPrices.get(productPrices.size() - 1).getText();
    }
}