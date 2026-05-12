package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.CartPage;
import pages.CheckOutPage;
import pages.HomePage;
import pages.StorePage;
import pojo.BillingAddress;
import pojo.Product;
import pojo.Users;
import uitls.ConfigLoader;
import uitls.JacksonUtils;
import uitls.ProductRepository;

import java.io.IOException;

public class MyFirstTestCase extends BaseTest {

//    @Test
    public void guestCheckoutUsingDirectBankTransfer() throws InterruptedException, IOException {

//        BillingAddress billingAddress = new BillingAddress("demo","user","San Francisco","San Francisco","94188","ajdj.dhj@gmail.com");
          String searchFor = "Blue";
        BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json",BillingAddress.class);
        Product product = ProductRepository.getProductById(1215);


        StorePage storePage =new HomePage(getDriver()).load()
                            .getHeader().clickStoreMenuLink().
                            search("Blue");
        Assert.assertEquals(storePage.getTitle(),"Search results: “"+searchFor+"”");

        storePage.getProductThumbnail()
                .clickAddToCartBtn(product.getName());
//        Thread.sleep(5000);
        CartPage cartPage= storePage.getProductThumbnail().clickViewCart();
        Assert.assertEquals(cartPage.getProductName(),product.getName());
        CheckOutPage checkOutPage = cartPage.
                clickCheckOutBtn().
                setBillingAddress(billingAddress).
                clickPlaceOrderBtn();
//        Thread.sleep(5000);
        Assert.assertEquals(checkOutPage.getNotice(),"Thank you. Your order has been received.");
    }


//    @Test
    public void loginCheckoutUsingDirectBankTransfer() throws InterruptedException, IOException {
        String searchFor = "Blue";
        BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json",BillingAddress.class);
        Product product = ProductRepository.getProductById(1215);
        Users users = new Users(ConfigLoader.getInstance().getUsername(), ConfigLoader.getInstance().getpassword());

        StorePage storePage =new HomePage(getDriver()).load().
                getHeader().clickStoreMenuLink().search("Blue");
        Assert.assertEquals(storePage.getTitle(),"Search results: “"+searchFor+"”");

        storePage.getProductThumbnail().clickAddToCartBtn("Blue Shoes");
//        Thread.sleep(5000);
        CartPage cartPage= storePage.getProductThumbnail().clickViewCart();
        Assert.assertEquals(cartPage.getProductName(),"Blue Shoes");
        CheckOutPage checkOutPage = cartPage.clickCheckOutBtn();
        checkOutPage.clickHereToLogin();
//        Thread.sleep(5000);

        checkOutPage.
                login(users).
                setBillingAddress(billingAddress).
                clickPlaceOrderBtn();
       Thread.sleep(5000);
        Assert.assertEquals(checkOutPage.getNotice(),"Thank you. Your order has been received.");
    }
}


