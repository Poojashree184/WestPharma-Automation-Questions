package pages;

import io.appium.java_client.windows.WindowsDriver;
import io.appium.java_client.windows.WindowsElement;

public class AlarmsClockPage {
    WindowsDriver<WindowsElement> driver;

    public AlarmsClockPage(WindowsDriver<WindowsElement> driver) {
        this.driver = driver;
    }

    public void clickTimerTab() {
        driver.findElementByName("Timer").click();
    }

    public void addNewTimer() {
        driver.findElementByName("Add new timer").click();
    }

    public void setTimer(String name, int minutes) {
        driver.findElementByAccessibilityId("TimerName").sendKeys(name);
        driver.findElementByAccessibilityId("Minutes").sendKeys(String.valueOf(minutes));
        driver.findElementByName("Save").click();
    }
}
