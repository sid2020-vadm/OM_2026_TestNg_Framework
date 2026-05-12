package uitls;

import java.util.Properties;

public class ConfigLoader {
    private final Properties properties;
    private static ConfigLoader configLoader;

    private ConfigLoader(){
        this.properties = PropertyUtils.propertyLoader("src/test/resources/config.properties");
    }

    public static ConfigLoader getInstance(){
        if(configLoader==null){
            configLoader = new ConfigLoader();
        }
            return configLoader;
    }

    public String getUrl(){
        String prop = properties.getProperty("baseUrl");
        if(prop!=null) return prop;
        else throw  new RuntimeException("property baseUrl is not mentioned in the properties file");
    }

    public String getUsername(){
        String prop = properties.getProperty("username");
        if(prop!=null) return prop;
        else throw  new RuntimeException("property baseUrl is not mentioned in the properties file");
    }

    public String getpassword(){
        String prop = properties.getProperty("password");
        if(prop!=null) return prop;
        else throw  new RuntimeException("property baseUrl is not mentioned in the properties file");
    }
}
