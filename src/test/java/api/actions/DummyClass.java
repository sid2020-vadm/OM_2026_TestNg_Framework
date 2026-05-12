package api.actions;

import pojo.Users;
import uitls.FakerUtils;

public class DummyClass {

    public static void main(String[] args) {
//        new SignUpApi().getAccount();
//        System.out.println(new SignUpApi().fetchRegisterNoncevalue());
//        String  value = new SignUpApi().fetchRegisterNoncevalueUsingJSoup();
//        System.out.println(value);
//        String username = "demouser"+FakerUtils.generateRandomNumber();
//        Users users = new Users();
//        users.setUsername(username);
//        users.setPassword("demopassword"+FakerUtils.generateRandomNumber());
//        users.setEmail(username+"@asw.com");
//       SignUpApi signUp =  new SignUpApi();
//       signUp.register(users);
//       System.out.println(signUp.getCookies());
//
//   guest user,not logged-in
//        CartApi cartApi = new CartApi();
//        cartApi.addToCart(1215,1);
//        System.out.println(cartApi.getCookies());


//        logged in
        String username = "demouser"+FakerUtils.generateRandomNumber();
        Users users = new Users();
        users.setUsername(username);
        users.setPassword("demopassword"+FakerUtils.generateRandomNumber());
        users.setEmail(username+"@asw.com");
       SignUpApi signUp =  new SignUpApi();
       signUp.register(users);
       System.out.println(signUp.getCookies());
        CartApi cartApi = new CartApi(signUp.getCookies());
        cartApi.addToCart(1215,1);
        System.out.println("Cart Cookies : "+cartApi.getCookies());

    }
}
