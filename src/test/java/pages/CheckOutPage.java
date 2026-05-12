package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pojo.BillingAddress;
import pojo.Users;

import java.time.Duration;
import java.util.List;

public class CheckOutPage extends BasePage {
    public CheckOutPage(WebDriver driver) {
        super(driver);
    }

    private final By firstName = By.cssSelector("#billing_first_name");
    private final By lastName = By.cssSelector("#billing_last_name");
    private final By addressLineOneField =By.cssSelector("#billing_address_1");
    private final By billingCityField = By.cssSelector("#billing_city");
    private final  By billingPostalCode = By.cssSelector("#billing_postcode");
    private final By billingEmailField = By.id("billing_email");
    private final  By placeOrderBtn=By.cssSelector("#place_order");
    private final By successNotice = By.cssSelector(".woocommerce-notice");
    private final By loginLink = By.cssSelector(".showlogin");
    private final By usernameField = By.cssSelector("#username");
    private final By passwordField = By.cssSelector("#password");
    private final By loginBtn =By.cssSelector("button[value='Login']");
    private final By overlay = By.cssSelector(".blockUI.blockOverlay");
    private final By countryDropDown = By.cssSelector("dropdown");
    private final By productName = By.cssSelector("td[class='product-name']");


    public  CheckOutPage load(){
        loadPage("/checkout");
        return  this;
    }
    public CheckOutPage enterFirstname(String name){
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        e.clear();
        e.sendKeys(name);
//        driver.findElement(firstName).clear();
//        driver.findElement(firstName).sendKeys(name);
        return this;
    }
    public CheckOutPage enterLastName(String name){
        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(name);
        return this;
    }

    public CheckOutPage enterAddressLineOne(String name){
        driver.findElement(addressLineOneField).clear();
        driver.findElement(addressLineOneField).sendKeys(name);
        return this;
    }

    public CheckOutPage enterCity(String name){
        driver.findElement(billingCityField).clear();
        driver.findElement(billingCityField).sendKeys(name);
        return this;
    }

    public CheckOutPage enterPostalCode(String name){
        driver.findElement(billingPostalCode).clear();
        driver.findElement(billingPostalCode).sendKeys(name);
        return this;
    }

    public CheckOutPage enterEmail(String name){
        driver.findElement(billingEmailField).clear();
        driver.findElement(billingEmailField).sendKeys(name);
        return this;
    }
    public CheckOutPage clickPlaceOrderBtn(){
        waitOverlayToDisappear(overlay);
        driver.findElement(placeOrderBtn).click();
        return this;
    }

    public String getNotice(){
        return  driver.findElement(successNotice).getText();
    }

    public CheckOutPage clickHereToLogin(){
        driver.findElement(loginLink).click();
        return this;
    }
    public CheckOutPage enterUserName(String name){
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(name);
        return this;
    }
    public CheckOutPage enterpassword(String name){
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(name);
        return this;
    }
    public CheckOutPage clickLoginBtn(){
        driver.findElement(loginBtn).click();
        return this;
    }

    public CheckOutPage login(Users users){
        return  enterUserName(users.getUsername()).
        enterpassword(users.getPassword()).
        clickLoginBtn();

    }

    public CheckOutPage selectCountryDropDown(String countryName){
        Select select = new Select(driver.findElement(countryDropDown));
        select.selectByVisibleText(countryName);
        return this;
    }

    public CheckOutPage setBillingAddress(BillingAddress billingAddress){
        return enterFirstname(billingAddress.getFirstName()).
                enterLastName(billingAddress.getLastName()).
                enterAddressLineOne(billingAddress.getAddressLineOne()).
                enterCity(billingAddress.getCity()).
                enterPostalCode(billingAddress.getPostalCode()).
                enterEmail(billingAddress.getEmail());
    }

    public String getProductName(){
        return  wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }

}
