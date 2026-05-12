package uitls;

import pojo.Product;

import java.io.IOException;

public class ProductRepository {

    public static Product getProductById(int id) throws IOException {

        Product[] products =
                JacksonUtils.deserializeJson("products.json", Product[].class);

        for (int i = 0; i < products.length; i++) {

            if (products[i].getId() == id) {
                return products[i];
            }
        }

        throw new RuntimeException("Product not found for id: " + id);
    }
}

