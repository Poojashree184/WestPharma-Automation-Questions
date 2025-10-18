package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By summaryCheckout = By.xpath("//p[@class='cart_navigation clearfix']//a[@title='Proceed to checkout']");
    By paymentHeader = By.xpath("//h1[contains(text(),'Please choose your payment method')]");

    public void fillDetails() {
        driver.findElement(summaryCheckout).click();
        // Add more steps if needed
    }

    public boolean isOnPaymentPage() {
        return driver.findElement(paymentHeader).isDisplayed();
    }
}
