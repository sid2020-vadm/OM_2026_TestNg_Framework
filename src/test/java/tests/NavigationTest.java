package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.StorePage;

public class NavigationTest extends BaseTest {

    @Test
    public void navigateFromHomeToStoreUsingMainMenu(){
        StorePage storePage =new HomePage(getDriver()).load()
                .getHeader().clickStoreMenuLink();
        Assert.assertEquals(storePage.getTitle(),"Store");
    }
}
