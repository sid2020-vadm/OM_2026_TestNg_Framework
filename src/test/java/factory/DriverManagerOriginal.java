package factory;

import constants.DriverType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.time.Duration;

public class DriverManagerOriginal {
    public WebDriver initializeDriver(String browser){
        WebDriver driver;
        String localbrowser= System.getProperty("browser","CHROME");
        switch (DriverType.valueOf(localbrowser)){
            case CHROME:
                driver = new ChromeDriver();
                break;
            case FIREFOX:
                driver = new FirefoxDriver();
            default:throw  new RuntimeException("invalid browser selected : "+browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        return driver;
    }
}
