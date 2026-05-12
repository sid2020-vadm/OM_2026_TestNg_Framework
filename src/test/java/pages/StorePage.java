package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.componants.MyHeader;
import pages.componants.ProductThumbnail;

public class StorePage extends BasePage {

    private ProductThumbnail productThumbnail;
    private MyHeader header;

    public StorePage(WebDriver driver) {
        super(driver);
    this.productThumbnail = new ProductThumbnail(driver);
        this.header= new MyHeader(driver);
    }

    private  final By searchField = By.id("woocommerce-product-search-field-0");
    private final By searchButton = By.cssSelector("button[value='Search']");
    private final By title = By.cssSelector(".woocommerce-products-header__title.page-title");
    private final By addToCartButton = By.cssSelector("a[aria-label='Add “Blue Shoes” to your cart']");
//    private final By viewCartLink = By.cssSelector("a[title='View cart']");

    public ProductThumbnail getProductThumbnail() {
        return productThumbnail;
    }

    public void setProductThumbnail(ProductThumbnail productThumbnail) {
        this.productThumbnail = productThumbnail;
    }

    public MyHeader getHeader() {
        return header;
    }

    public void setHeader(MyHeader header) {
        this.header = header;
    }

    public Boolean isLoaded(){
        return  wait.until(ExpectedConditions.urlContains("/store"));
    }

    public StorePage load(){
        loadPage("/store");
        return this;
    }

    public StorePage enterTextInSearchField(String item){
        driver.findElement(searchField).sendKeys(item);
        return this;
    }

    public StorePage clickSearchBtn(){
        driver.findElement(searchButton).click();
        return this;
    }

   public String  getTitle(){
       return driver.findElement(title).getText();
   }



   public StorePage search(String item){
       driver.findElement(searchField).sendKeys(item);
       driver.findElement(searchButton).click();
       return this;
   }

    //   private  By getAddToCartBtnElement(String productname){
//        return By.cssSelector("a[aria-label='Add “"+productname+"” to your cart']");
//   }

//   public StorePage clickAddToCartBtn(String productname){
//       By addToCartButton = getAddToCartBtnElement(productname);
//        driver.findElement(addToCartButton).click();
//        return this;
//   }

//   public CartPage clickViewCart(){
//        driver.findElement(viewCartLink).click();
//        return new CartPage(driver);
//   }
}
