package utils;



import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.windows.WindowsDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class DriverManager {
    public static WindowsDriver<WindowsElement> driver;

    public static void initDriver() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("app", "Microsoft.WindowsAlarms_8wekyb3d8bbwe!App");
        caps.setCapability("platformName", "Windows");
        caps.setCapability("deviceName", "WindowsPC");

        driver = new WindowsDriver<>(new URL("http://127.0.0.1:4723"), caps);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
