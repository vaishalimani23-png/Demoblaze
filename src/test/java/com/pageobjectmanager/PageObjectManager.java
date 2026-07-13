package com.pageobjectmanager;

import Utility.FileReaderManager;
import com.pageobjectmodel.AddToCart;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchProductPage;

//import static com.pageobjectmodel.SearchProductPage.addToCart;

public class PageObjectManager {
    private LoginPage loginPage;
    private FileReaderManager fileReaderManager;

    private static PageObjectManager pageObjectManager;
    private static SearchProductPage searchProductPage;
    private static AddToCart addToCart;

    public LoginPage getLoginPage() {
        if (loginPage== null){
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public FileReaderManager getFileReaderManager() {
        if(fileReaderManager== null){
            fileReaderManager = new FileReaderManager();
        }


        return fileReaderManager;
    }

    public static PageObjectManager getPageObjectManager() {
        if(pageObjectManager == null){
            pageObjectManager = new PageObjectManager();
        }
        return pageObjectManager;
    }

    public static SearchProductPage getSearchProductPage() {
        if(searchProductPage == null){
            searchProductPage = new SearchProductPage();
        }
        return searchProductPage;
    }

    public static AddToCart getAddToCart() {
        if (addToCart == null) {
            addToCart = new AddToCart();
        }
        return addToCart;

    }
}