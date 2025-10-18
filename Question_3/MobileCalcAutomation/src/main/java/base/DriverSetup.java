package base;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import java.util.Properties;
import java.io.FileInputStream;

public class DriverSetup {
    public static AndroidDriver driver;

    public static void initDriver() {
        try {
            Properties prop = new Properties();
            prop.load(new FileInputStream("config/config.properties"));

            DesiredCapabilities dc = new DesiredCapabilities();
            dc.setCapability("platformName", prop.getProperty("platform"));
            dc.setCapability("deviceName", prop.getProperty("deviceName"));
            dc.setCapability("appPackage", prop.getProperty("appPackage"));
            dc.setCapability("appActivity", prop.getProperty("appActivity"));
            dc.setCapability("noReset", true);

            driver = new AndroidDriver(new URL(prop.getProperty("appiumURL")), dc);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
