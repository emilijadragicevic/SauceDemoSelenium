package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends BaseTest {

    public CheckoutOverviewPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement pageTitle;

    @FindBy(className = "inventory_item_name")
    public WebElement itemName;

    @FindBy(id = "finish")
    public WebElement finishButton;

    public String pageTitleText() {
        return pageTitle.getText();
    }

    public String itemNameText() {
        return itemName.getText();
    }

    public void clickOnFinishButton() {
        finishButton.click();
    }
}