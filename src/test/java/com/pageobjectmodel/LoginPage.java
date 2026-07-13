package com.pageobjectmodel;

import InterfaceElements.LoginPageInterfaceElements;
import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


    public class LoginPage extends Base_Class implements LoginPageInterfaceElements {
       @FindBy(id = login_id)
       private static WebElement login;

       @FindBy(css=username_css )
       private static WebElement username;

       @FindBy(xpath = password_xpath)
       private static WebElement password;

       @FindBy(xpath = signin_xpath)
       private static WebElement signin;

        public static WebElement getLogin() {
            return login;
        }

        public static WebElement getUsername() {
            return username;
        }

        public static WebElement getPassword() {
            return password;
        }

        public static WebElement getSignin() {
            return signin;
        }

        public LoginPage() {
            PageFactory.initElements(driver, this);

        }
       public static void validLogin() throws InterruptedException{
           clickOnElement(login);
           Thread.sleep(5000);
           passInput(username, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("username"));
           passInput(password, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("password"));
           clickOnElement(signin);
           Thread.sleep(4000);
       }




   }

