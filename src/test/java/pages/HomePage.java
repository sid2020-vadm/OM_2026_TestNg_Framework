package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.componants.MyHeader;
import pages.componants.ProductThumbnail;

public class HomePage extends BasePage {
    private MyHeader header;
    private ProductThumbnail productThumbnail;

    public HomePage(WebDriver driver) {
        super(driver);
        this.header=new MyHeader(driver);
        this.productThumbnail=new ProductThumbnail(driver);
    }

    public MyHeader getHeader() {
        return header;
    }

    public void setHeader(MyHeader header) {
        this.header = header;
    }

    public ProductThumbnail getProductThumbnail() {
        return productThumbnail;
    }

    public void setProductThumbnail(ProductThumbnail productThumbnail) {
        this.productThumbnail = productThumbnail;
    }

//   private final By storeMenuLink = By.cssSelector("#menu-item-1227 >a");
//    private final By viewCartLink = By.cssSelector("a[title='View cart']");

    public HomePage load(){
        loadPage("/");
        wait.until(ExpectedConditions.titleContains("AskOmDch"));
        return this;
    }

//    fluent interface -- return object of 'store page'
//    public StorePage clickStoreMenuLink(){
//        driver.findElement(storeMenuLink).click();
//        return  new StorePage(driver);
//    }

//    private  By getAddToCartBtnElement(String productname){
//        return By.cssSelector("a[aria-label='Add “"+productname+"” to your cart']");
//    }
//
//    public HomePage clickAddToCartBtn(String productname){
//        By addToCartButton = getAddToCartBtnElement(productname);
//        driver.findElement(addToCartButton).click();
//        return this;
//    }
//
//    public CartPage clickViewCart(){
//        driver.findElement(viewCartLink).click();
//        return new CartPage(driver);
//    }

}
