package Utility;

import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager {
    private static FileInputStream fileInputStream;
    private static Properties properties;
    public static void setupProperty(){

        File file = new File("C:\\Users\\VAISHALI\\IdeaProjects\\Maven_Project\\src\\main\\resources\\TestData.properties");

        try {
            fileInputStream = new FileInputStream(file);
            properties =  new Properties();
            properties.load(fileInputStream);
        }catch (FileNotFoundException e){
            Assert.fail("Error : OCCURE DURING FILE LOAD");
        }catch (IOException e){
            Assert.fail("Error : OCCURE DURING FILE LOAD");
    }
}
public static String getProperty(String value){
    setupProperty();
    String property = properties.getProperty(value);
    return property;
    }

    public static void main(String[] args){

        System.out.println(getProperty("username"));
    }
}

