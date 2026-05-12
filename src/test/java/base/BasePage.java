package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import uitls.ConfigLoader;

import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected  WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver,Duration.ofSeconds(15));
    }

    public void loadPage(String endpoint){
        driver.get(ConfigLoader.getInstance().getUrl()+endpoint);
    }

    public void waitOverlayToDisappear(By overlay){
        List<WebElement> overlays= driver.findElements(overlay);
        if(!overlays.isEmpty()){
            wait.until(ExpectedConditions.invisibilityOfAllElements(overlays));

        }else {
            System.out.println("overlay not found");
        }
    }

    public WebElement waitForElementToBeVisible(By element){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }
}
