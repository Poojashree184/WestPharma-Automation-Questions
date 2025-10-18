package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.*;
import pages.*;
import utils.DriverFactory;
import utils.LoggerUtil;

public class CheckoutSteps {

    WebDriver driver = DriverFactory.getDriver();
    HomePage homePage = new HomePage(driver);
    ProductPage productPage = new ProductPage(driver);
    CartPage cartPage = new CartPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);

    @Given("I launch the application")
    public void launchApp() {
        driver.get("http://www.automationpractice.pl/index.php");
        LoggerUtil.logInfo("Application launched");
    }

    @When("I search and select a product")
    public void searchProduct() {
        homePage.search("Dress");
        productPage.selectFirstProduct();
        LoggerUtil.logInfo("Product selected");
    }

    @And("I add the product to cart")
    public void addToCart() {
        productPage.addToCart();
        LoggerUtil.logInfo("Product added to cart");
    }

    @And("I proceed to checkout")
    public void proceedToCheckout() {
        cartPage.proceedToCheckout();
        checkoutPage.fillDetails();
        LoggerUtil.logInfo("Checkout steps completed");
    }

    @Then("I should reach the payment page")
    public void verifyPaymentPage() {
        Assert.assertTrue(checkoutPage.isOnPaymentPage());
        LoggerUtil.logInfo("Reached payment page");
    }
}
