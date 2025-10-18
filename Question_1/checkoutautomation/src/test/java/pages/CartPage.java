package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By proceedButton = By.xpath("//a[@title='Proceed to checkout']");

    public void proceedToCheckout() {
        driver.findElement(proceedButton).click();
    }
}
