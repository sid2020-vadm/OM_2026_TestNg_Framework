package tests;

import base.BaseTest;
import dataProviders.DataProviders;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.StorePage;
import pojo.Product;
import uitls.JacksonUtils;
import uitls.ProductRepository;

import java.io.IOException;

public class AddToCartTest extends BaseTest {

    @Test
    public void addToCartFromStorePage() throws IOException {
        Product product = ProductRepository.getProductById(1215);
        CartPage cartPage = new StorePage(getDriver()).load()
                .getProductThumbnail().clickAddToCartBtn(product.getName()).clickViewCart();
        Assert.assertEquals(cartPage.getProductName(),product.getName());
    }

    @Test(dataProvider = "featuredProducts", dataProviderClass = DataProviders.class)
    public void addToCartFeaturedProduct(Product product){
       CartPage cartPage = new HomePage(getDriver()).load()
               .getProductThumbnail().clickAddToCartBtn(product.getName())
                .clickViewCart();
        Assert.assertEquals(cartPage.getProductName(),product.getName());

    }


}
