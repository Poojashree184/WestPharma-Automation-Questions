package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By tshirts = By.xpath("//div[@id='block_top_menu']//a[text()='T-shirts']");

    public void search(String productName) {
        driver.findElement(tshirts).click(); 
    }
}