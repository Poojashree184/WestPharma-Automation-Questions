package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }
  
    By addToCartButton = By.xpath("//span[text()='Add to cart']/../../../..");

    
    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }
}
