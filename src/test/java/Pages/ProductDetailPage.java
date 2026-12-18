package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage extends BaseTest {

    public ProductDetailPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_details_name")
    public WebElement productName;

    @FindBy(className = "inventory_details_desc")
    public WebElement productDescription;

    @FindBy(className = "inventory_details_price")
    public WebElement productPrice;

    @FindBy(css = ".inventory_details_img_container img")
    public WebElement productImage;

    @FindBy(id = "add-to-cart")
    public WebElement addToCartButton;

    @FindBy(id = "back-to-products")
    public WebElement backToProductsButton;

    public String productNameText() {
        return productName.getText();
    }

    public void clickOnBackToProductsButton() {
        backToProductsButton.click();
    }
}