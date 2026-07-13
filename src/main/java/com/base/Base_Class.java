package com.base;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.time.Duration;

public abstract class Base_Class {

    public static WebDriver driver;

    protected static WebDriver launchBrowser(String browserName) {
        try {
            if (browserName.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browserName.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browserName.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } else {
                System.out.println("Invalid browser name: " + browserName);
            }
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING BROWSER LAUNCH");
        }
        driver.manage().window().maximize();
        return driver;
    }

    protected static void launchUrl(String url) {
        try {
            driver.get(url);
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING URL LAUNCH");
        }
    }

    protected static void clickOnElement(org.openqa.selenium.WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING CLICKING ON ELEMENT");
        }
    }

    protected static void passInput(org.openqa.selenium.WebElement element, String input) {
        try {
            element.sendKeys(input);
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING PASSING INPUT");
        }
    }

    protected static void browserTermination() {
        try {
            driver.quit();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING BROWSER TERMINATION");
        }
    }

    protected static void selectOptions(WebElement element, String type, String value) {
        Select select = new Select(element);
        try {
            if (type.equalsIgnoreCase("text")) {
                select.selectByVisibleText(value);
            } else if (type.equalsIgnoreCase("value")) {
                select.selectByValue(value);
            } else if (type.equalsIgnoreCase("index")) {
                select.selectByIndex(Integer.parseInt(value));
            }
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING SELECTING OPTIONS");
        }
    }

    protected static void navigateTo(String url) {
        try {
            driver.get(url);
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING NAVIGATION");
        }
    }

    protected static String getCurrentUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING GETTING CURRENT URL");
            return null;
        }
    }

    protected static void navigateRefresh() {
        try {
            driver.navigate().refresh();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING PAGE REFRESH");
        }
    }

    protected static void navigateBack() {
        try {
            driver.navigate().back();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING NAVIGATING BACK");
        }
    }

    protected static void navigateForward() {
        try {
            driver.navigate().forward();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING NAVIGATING FORWARD");
        }

    }

    protected static void robotMethod(int Keycode) throws AWTException {
        Robot robot = new Robot();
        try {
            robot.keyPress(Keycode);
            robot.keyRelease(Keycode);
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING ROBOT METHOD");
        }

    }

    protected static void frameMethod(WebElement element, String type) {
        try {
            if (type.equalsIgnoreCase("webelement")) {
                driver.switchTo().frame(element);
            } else if (type.equalsIgnoreCase("index")) {
                driver.switchTo().frame(element);
            } else if (type.equalsIgnoreCase("nameorid")) {
                driver.switchTo().frame(element);
            } else if (type.equalsIgnoreCase("defaultcontent")) {
                driver.switchTo().defaultContent();
            } else if (type.equalsIgnoreCase("parentframe")) {
                driver.switchTo().parentFrame();
            }
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING FRAME METHOD");
        }
    }

    protected static void browserMethod(String type) {
        try {
            if (type.equalsIgnoreCase("gettitle")) {
                String title = driver.getTitle();
                System.out.println(title);
            } else if (type.equalsIgnoreCase("getcurrenturl")) {
                String currentUrl = driver.getCurrentUrl();
                System.out.println(currentUrl);
            } else if (type.equalsIgnoreCase("getpagesource")) {
                String pageSource = driver.getPageSource();
                System.out.println(pageSource);
            }
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING BROWSER METHOD");
        }

    }

    protected static void elementValidation(WebElement element, String type) {
        try {
            if (type.equalsIgnoreCase("displayed")) {
                Assert.assertTrue("Element is not displayed", element.isDisplayed());
            } else if (type.equalsIgnoreCase("enabled")) {
                Assert.assertTrue("Element is not enabled", element.isEnabled());
            } else if (type.equalsIgnoreCase("selected")) {
                Assert.assertTrue("Element is not selected", element.isSelected());
            }
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING ELEMENT VALIDATION");
        }
    }

    protected static void implicitWait(String type, int time) {
        try {
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(time));
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING IMPLICIT WAIT");
        }
    }

    protected static void getAttributeMethod(WebElement element, String attributeName) {
        try {
            String attributeNameA = element.getAttribute(attributeName);
            System.out.println(attributeNameA);
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING GET ATTRIBUTE METHOD");
        }
    }

    protected static void getTextMethod(WebElement element) {
        try {
            String text = element.getText();
            System.out.println(text);
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING GET TEXT METHOD");
        }
    }
    protected static void explicitWait(WebElement element,int time,String type){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
      try {
            if (type.equalsIgnoreCase("visibilityofelement")) {
               wait.until(ExpectedConditions.visibilityOf(element));
    }else if (type.equalsIgnoreCase("elementtobeclickable")) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }else if (type.equalsIgnoreCase("selected")) {
        wait.until(ExpectedConditions.elementToBeSelected(element));
    }
} catch (Exception e) {
          Assert.fail("Error: OCCURRED DURING EXPLICIT WAIT");
      }
    }
    protected static void scrollToElement(WebElement element){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    protected static void fluentWait(WebElement element,int time,int pollingTime,String type){
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(time))
                .pollingEvery(Duration.ofSeconds(pollingTime));
        try {
            if (type.equalsIgnoreCase("visibilityofelement")) {
                wait.until(ExpectedConditions.visibilityOf(element));
            }else if (type.equalsIgnoreCase("elementtobeclickable")) {
                wait.until(ExpectedConditions.elementToBeClickable(element));
            }else if (type.equalsIgnoreCase("selected")) {
                wait.until(ExpectedConditions.elementToBeSelected(element));
            }
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING FLUENT WAIT");
        }
    }

    protected static void closeBrowser(){
        try {
            driver.quit();
        } catch (Exception e) {
            Assert.fail("Error: OCCURRED DURING BROWSER CLOSE");
        }
    }
}







