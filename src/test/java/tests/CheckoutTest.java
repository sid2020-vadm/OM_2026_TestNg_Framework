package tests;

import api.actions.CartApi;
import api.actions.SignUpApi;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckOutPage;
import pojo.BillingAddress;
import pojo.Product;
import pojo.Users;
import uitls.ConfigLoader;
import uitls.FakerUtils;
import uitls.JacksonUtils;
import uitls.ProductRepository;

import java.io.IOException;

public class CheckoutTest extends BaseTest {

    @Test
    public void guestCheckOutUsingDirectBankTransfer() throws IOException, InterruptedException {
        BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json",BillingAddress.class);
//        load page
        CheckOutPage checkOutPage = new CheckOutPage(getDriver()).load();
//        call API and then inject cookies browser
        CartApi cartApi = new CartApi();
        cartApi.addToCart(1215,1);
//      inject cart api cookies to browser
        addCookiesToBrowser(cartApi.getCookies());
//        load page again
        checkOutPage.load().
                setBillingAddress(billingAddress).
                clickPlaceOrderBtn();
        Assert.assertEquals(checkOutPage.getNotice(),"Thank you. Your order has been received.");
    }

    @Test
    public void loginAndCheckoutUsingDirectBankTrasnfer() throws IOException, InterruptedException {
        BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json",BillingAddress.class);
        //        Step 1 Signup
        String username = "demouser"+ FakerUtils.generateRandomNumber();
        Users users = new Users();
        users.setUsername(username);
        users.setPassword("demopassword"+FakerUtils.generateRandomNumber());
        users.setEmail(username+"@asw.com");
        SignUpApi signUp =  new SignUpApi();
        signUp.register(users);
//          Add to cart
        CartApi cartApi = new CartApi(signUp.getCookies());
        Product product = ProductRepository.getProductById(1215);
        cartApi.addToCart(product.getId(),1);

        CheckOutPage checkOutPage = new CheckOutPage(getDriver()).load();
        Thread.sleep(5000);

//        inject sign up cookies to browser so that user logged-in when page loads
        addCookiesToBrowser(signUp.getCookies());

//        load page again
        checkOutPage.load().
                setBillingAddress(billingAddress).
                clickPlaceOrderBtn();
        Assert.assertEquals(checkOutPage.getNotice(),"Thank you. Your order has been received.");
    }
}
