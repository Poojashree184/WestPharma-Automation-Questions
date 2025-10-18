package pages;

import base.DriverSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CalculatorPage {
    public void tapDigit(String digitId) {
        DriverSetup.driver.findElement(By.id(digitId)).click();
    }

    public void tapAdd() {
        DriverSetup.driver.findElement(By.id("com.coloros.calculator:id/op_add")).click();
    }

    public void tapEquals() {
        DriverSetup.driver.findElement(By.id("com.coloros.calculator:id/eq")).click();
    }

    public String getResult() {
        WebElement result = DriverSetup.driver.findElement(By.id("com.coloros.calculator:id/result"));
        return result.getText();
    }
}
