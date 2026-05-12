package uitls;

import com.github.javafaker.Faker;

public class FakerUtils {
    public static Long generateRandomNumber(){
        Faker faker = new Faker();
        return faker.number().randomNumber(4,true);
    }
}
