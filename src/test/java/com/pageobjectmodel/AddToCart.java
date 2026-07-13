package com.pageobjectmodel;

import InterfaceElements.AddToCartInterfaceElements;
import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static InterfaceElements.AddToCartInterfaceElements.*;

public class AddToCart extends Base_Class implements AddToCartInterfaceElements {
    @FindBy(xpath = city)
    private static WebElement cityInput;

    @FindBy(xpath = month)
    private static WebElement monthInput;

    @FindBy(xpath = year)
    private static WebElement yearInput;

    @FindBy(xpath = purchase_button)
    private static WebElement purchaseButton;

    @FindBy(xpath = close_button)
    private static WebElement closeButton;

    @FindBy(xpath = placeorder_xpath)
    private static WebElement placeOrderButton;

    @FindBy(xpath = add_to_cart)
    private static WebElement addToCartButton;

    @FindBy(xpath = cart_xpath)
    private static WebElement cartButton;

    @FindBy(xpath = country_input)
    private static WebElement countryInput;

    @FindBy(xpath = purchase_order_button)
    private static WebElement purchaseOrderButton;

    @FindBy(xpath = name)
    private static WebElement nameInput;

    @FindBy(xpath = credit_card)
    private static WebElement creditCardInput;


    public AddToCart() {
        PageFactory.initElements(driver, this);
    }

    public static void addToCart() throws InterruptedException {
        clickOnElement(addToCartButton);
        Thread.sleep(3000);
        clickOnElement(placeOrderButton);
        Thread.sleep(3000);
        passInput(nameInput, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("name"));
        passInput(countryInput, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("country"));
        passInput(cityInput, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("city"));
        passInput(monthInput, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("month"));
        passInput(yearInput, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("year"));
        passInput(creditCardInput, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("credit_card"));
        clickOnElement(purchaseButton);
        Thread.sleep(3000);
        clickOnElement(closeButton);
    }
}

