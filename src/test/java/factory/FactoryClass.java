package factory;

import constants.DriverType;

public class FactoryClass {

     public static DriverManager getManager(DriverType driverType){
        switch (driverType){
            case CHROME -> {
                return new ChromeDriverManager();
            }
            case FIREFOX -> {
                return new FireFoxDriverManager();
            }
            default -> throw new IllegalStateException("Invalid driver : "+driverType);
        }
    }
}
