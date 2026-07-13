package com.pageobjectmodel;

import InterfaceElements.SearchProductInterfaceElements;
import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProductPage extends Base_Class implements SearchProductInterfaceElements{
   // @FindBy(xpath = laptop_option)
    //private static WebElement laptopOption;

    @FindBy(xpath = product_name_xpath)
    private static WebElement productName;

    @FindBy(xpath = add_to_cart)
    private static WebElement addToCart;

    public SearchProductPage() {
        PageFactory.initElements(driver, this);
    }
    public static void searchProduct() throws InterruptedException{
        //clickOnElement(laptopOption);
         //passInput(laptopOption, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("laptopOption"));
        //passInput(productName, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("productName"));
        clickOnElement(productName);
        Thread.sleep(3000);
        clickOnElement(addToCart);
    }
    }

