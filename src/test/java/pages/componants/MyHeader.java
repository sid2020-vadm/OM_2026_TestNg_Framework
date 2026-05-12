package pages.componants;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.StorePage;

public class MyHeader extends BasePage {
    private final By storeMenuLink = By.cssSelector("#menu-item-1227 >a");

    public MyHeader(WebDriver driver) {
        super(driver);
    }
    public StorePage clickStoreMenuLink(){
        driver.findElement(storeMenuLink).click();
        return  new StorePage(driver);
    }
}
