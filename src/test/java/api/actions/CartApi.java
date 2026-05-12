package api.actions;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Cookies;
import io.restassured.response.Response;
import uitls.ConfigLoader;

import java.util.HashMap;


public class CartApi {
    private Cookies cookies;

    public CartApi(){};

    public CartApi(Cookies cookies) {
        this.cookies = cookies;
    }

    public Cookies getCookies() {
        return cookies;
    }


    public Response addToCart(int productId,int quantity){
        HashMap<String,Object> formparams = new HashMap<>();
        formparams.put("product_sku","");
        formparams.put("product_id",productId);
        formparams.put("quantity",quantity);

        if(cookies== null) {
            cookies = new Cookies();
        }

        Response response= RestAssured.given()
                .baseUri(ConfigLoader.getInstance().getUrl())
                .contentType(ContentType.URLENC)
                .cookies(cookies)
                .formParams(formparams)
                .log().all()
                .when()
                .post("/?wc-ajax=add_to_cart")
                .then()
                .log().all()
                .extract().response();

        if(response.getStatusCode() != 200){
            throw new RuntimeException("Failed to add product  : "+productId+ " to the cart");
        }
        this.cookies=response.getDetailedCookies();
        return response;
    }
    }

