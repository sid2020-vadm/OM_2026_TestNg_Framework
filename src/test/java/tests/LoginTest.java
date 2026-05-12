package tests;

import api.actions.CartApi;
import api.actions.SignUpApi;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckOutPage;
import pojo.Product;
import pojo.Users;
import uitls.FakerUtils;
import uitls.ProductRepository;

import java.io.IOException;

public class LoginTest extends BaseTest {

    @Test
    public void loginDuringCheckout() throws IOException, InterruptedException {
//        Step 1 Signup
        String username = "demouser"+ FakerUtils.generateRandomNumber();
        Users users = new Users();
        users.setUsername(username);
        users.setPassword("demopassword"+FakerUtils.generateRandomNumber());
        users.setEmail(username+"@asw.com");
        SignUpApi signUp =  new SignUpApi();
        signUp.register(users);
//          Add to cart
        CartApi cartApi = new CartApi();
        Product product = ProductRepository.getProductById(1215);
        cartApi.addToCart(product.getId(),1);

//        load page
        CheckOutPage checkOutPage = new CheckOutPage(getDriver()).load();
        Thread.sleep(5000);

//        inject cookies to browser
        addCookiesToBrowser(cartApi.getCookies());

//        load page again
        checkOutPage.load();
        Thread.sleep(5000);

//      login
        checkOutPage.clickHereToLogin()
                .login(users);
        Thread.sleep(5000);


//        validates same product added in CartPage is visible in checkoutPage
        Assert.assertTrue(checkOutPage.getProductName().contains(product.getName()));










    }
}
