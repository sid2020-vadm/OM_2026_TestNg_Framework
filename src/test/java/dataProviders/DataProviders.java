package dataProviders;

import org.testng.annotations.DataProvider;
import pojo.Product;
import uitls.JacksonUtils;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name="featuredProducts",parallel = true)
    public Object[] getFeaturedProducts() throws IOException {
        return JacksonUtils.deserializeJson("products.json", Product[].class);
    }
}
