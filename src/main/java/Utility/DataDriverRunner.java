package Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DataDriverRunner {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.youtube.com/");

        String search = ReadExcelData.getParticularData(3,0);
        driver.findElement(By.name("search_query")).sendKeys(search);
        driver.findElement(By.xpath("//button[@aria-label='Search'][1]")).click();



    }
}
