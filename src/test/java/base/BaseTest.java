package base;

import constants.DriverType;
import factory.FactoryClass;
import io.restassured.http.Cookies;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import uitls.CookieUtils;

import javax.imageio.ImageIO;
import java.io.File;
import java.util.List;

public class BaseTest {
    private ThreadLocal<WebDriver> lcdriver = new ThreadLocal<>();

    private void setDriver(WebDriver driver){
        this.lcdriver.set(driver);
    }
    protected WebDriver getDriver(){
        return this.lcdriver.get();
    }

    @Parameters("browser")
    @BeforeMethod
    public synchronized void startDriver(@Optional String browser){
        //driver = new DriverManager().initializeDriver(browser);
//        setDriver(new DriverManagerOriginal().initializeDriver(browser));
        setDriver(FactoryClass.getManager(DriverType.valueOf(browser)).createDriver());
        System.out.println("current thread is :"+Thread.currentThread().threadId()+" ," +
                "Driver : "+getDriver());
    }

    @Parameters("browser")
    @AfterMethod
    public synchronized void quitDriver(@Optional String browser,ITestResult result){
        System.out.println("current thread is :"+Thread.currentThread().threadId()+" ," +
                "Driver : "+getDriver());
        if (result.getStatus() == ITestResult.FAILURE){
            File destFile = new File("scr"+ File.separator+browser+File.separator+result.getTestClass().getRealClass().getSimpleName()
                    +"_"+result.getMethod().getMethodName()+".png");
//            call take screenshot
//            takeScreenshot(destFile);
            takeScreeshotWithAshot(destFile);
        }
        getDriver().quit();
    }

    public void addCookiesToBrowser(Cookies restCookies){
        List<Cookie> seleniumCookies = CookieUtils.convertRestCookiesToSeleniumCookies(restCookies);
        for (Cookie seleniumCookie:seleniumCookies){
            getDriver().manage().addCookie(seleniumCookie);
        }
    }

    private void takeScreenshot(File destFile){
        TakesScreenshot takesScreenshot = (TakesScreenshot) getDriver();
        File srcFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        srcFile.renameTo(destFile);
    }

    protected void takeScreeshotWithAshot(File destFile){
        Screenshot screenshot =new AShot()
                .shootingStrategy(ShootingStrategies.viewportPasting(100))
                .takeScreenshot(getDriver());
        try{
            ImageIO.write(screenshot.getImage(),"PNG",destFile);
        }catch (Exception e){
            e.printStackTrace();
        }
    }



}
