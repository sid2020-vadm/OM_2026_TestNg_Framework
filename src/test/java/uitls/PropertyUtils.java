package uitls;

import java.io.*;
import java.util.Properties;

public class PropertyUtils {
    public static Properties propertyLoader(String filePath){
        Properties properties = new Properties();
        BufferedReader reader;
        try{
            reader = new BufferedReader(new FileReader(filePath));
            try{
                properties.load(reader);
                reader.close();
            }catch (IOException e){
                e.printStackTrace();
                throw new RuntimeException("failed to load properties file");
            }
        }catch (FileNotFoundException e){
            e.printStackTrace();
            throw new RuntimeException("properties file nort found");
        }

        return properties;
    }
}
