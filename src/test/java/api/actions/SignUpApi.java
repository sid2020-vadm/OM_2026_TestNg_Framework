package api.actions;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Cookies;
import io.restassured.response.Response;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import pojo.Users;
import uitls.ConfigLoader;

import java.util.HashMap;

public class SignUpApi {

    private Cookies cookies;
//  cookies used to save response cookies from register api call
    public Cookies getCookies() {
        return cookies;
    }
//    groovy path
public String fetchRegisterNoncevalueUsingGroovy(){
        Response response = getAccount();
        return response.htmlPath().getString("**.findAll{it.@name='woocommerce-register-nonce'}.@value");
}

// using Jsoup
public String fetchRegisterNoncevalueUsingJSoup(){
    Response response = getAccount();
    Document document = Jsoup.parse(response.body().asString());
    Element element = document.selectFirst("#woocommerce-register-nonce");

    if (element == null) {
        throw new RuntimeException(
                "Register nonce not found in account page response");
    }

    return element.attr("value");
}
    public Response getAccount(){
        Cookies cookies1 = new Cookies();
        Response response =RestAssured.given()
                .baseUri(ConfigLoader.getInstance().getUrl())
                .cookies(cookies1)
                .log().all()
                .when()
                .get("/account")
                .then()
                .log().all()
                .extract().response();

        if(response.getStatusCode() != 200){
            throw new RuntimeException("Failed to fetch new account : "+response.statusCode());
        }
        return response;

    }

    public Response register(Users users){
        Cookies cookies1 = new Cookies();
        HashMap<String,String> formparams = new HashMap<>();
        formparams.put("username",users.getUsername());
        formparams.put("email",users.getEmail());
        formparams.put("password",users.getPassword());
        formparams.put("woocommerce-register-nonce", fetchRegisterNoncevalueUsingJSoup());
        formparams.put("register","Register");


        Response response=RestAssured.given()
                .baseUri(ConfigLoader.getInstance().getUrl())
                .contentType(ContentType.URLENC)
                .cookies(cookies1)
                .formParams(formparams)
                .log().all()
                .when()
                .post("/account")
                .then()
                .log().all()
                .extract().response();

        if(response.getStatusCode() != 302){
            throw new RuntimeException("Failed to fetch new account : "+response.statusCode());
        }
        this.cookies=response.getDetailedCookies();
        return response;
    }
}
