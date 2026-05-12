package pages.componants;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.HomePage;

public class ProductThumbnail extends BasePage {

    public ProductThumbnail(WebDriver driver) {
        super(driver);
    }
    private final By viewCartLink = By.cssSelector("a[title='View cart']");

    private By getAddToCartBtnElement(String productname){
        return By.cssSelector("a[aria-label='Add “"+productname+"” to your cart']");
    }

    public ProductThumbnail clickAddToCartBtn(String productname){
        By addToCartButton = getAddToCartBtnElement(productname);
        driver.findElement(addToCartButton).click();
        return this;
    }

    public CartPage clickViewCart(){
        driver.findElement(viewCartLink).click();
        return new CartPage(driver);
    }
}
