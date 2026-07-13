package com.runner;


import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.util.Date;

public class TestRunner extends Base_Class {
    public static void main(String[] args) throws InterruptedException, IOException {
        launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("url"));
        PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
       PageObjectManager.getPageObjectManager().getSearchProductPage().searchProduct();
       PageObjectManager.getPageObjectManager().getAddToCart().addToCart();




       driver.get("https://www.google.com/");
       driver.manage().window().maximize();
        Date currentDate = new Date();
        String datefile =  currentDate.toString().replace(":", "_").replace(" ", "_");
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination = new File("C:\\Users\\VAISHALI\\IdeaProjects\\Maven_Project\\src\\test\\Screenshots\\screenshot_" + datefile + ".png");

        FileHandler.copy(screenshot, destination);
        System.out.println("Screenshot saved to: " + destination.getAbsolutePath());

        driver.quit();

    }



}
