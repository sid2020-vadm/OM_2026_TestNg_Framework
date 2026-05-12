package uitls;

import io.restassured.http.Cookies;
import org.openqa.selenium.Cookie;

import java.util.ArrayList;
import java.util.List;

public class CookieUtils {

    public static List<Cookie> convertRestCookiesToSeleniumCookies(Cookies restCookies){

//        List<Cookie> seleniumCookies = new ArrayList<>();
//        for (io.restassured.http.Cookie restCookie: restCookies.asList()){
//            Cookie seleniumCookie = new Cookie(
//                    restCookie.getName(),
//                    restCookie.getValue(),
//                    restCookie.getDomain(),
//                    restCookie.getPath(),
//                    restCookie.getExpiryDate(),
//                    restCookie.isSecured(),
//                    restCookie.isHttpOnly()
//            );
//            seleniumCookies.add(seleniumCookie);
//        }
//        return seleniumCookies;

        List<io.restassured.http.Cookie> restAssuredCookies = new ArrayList<>();
            restAssuredCookies = restCookies.asList();
        List<Cookie> seleniumCookies = new ArrayList<>();
        for(io.restassured.http.Cookie restCookie: restAssuredCookies){
            seleniumCookies.add(new Cookie(restCookie.getName(), restCookie.getValue(), restCookie.getDomain(),
                    restCookie.getPath(),restCookie.getExpiryDate(),restCookie.isSecured(),restCookie.isHttpOnly(),
                    restCookie.getSameSite()));
        }
        return seleniumCookies;
    }
}
