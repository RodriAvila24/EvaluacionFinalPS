package edu.pe.cibertec.config;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;

public class AppiumConfig {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            initDriver();
        }
        return driver;
    }

    private static void initDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName("emulator-5554")
                    .setAutomationName("UiAutomator2")
                    .setApp("C:\\Users\\Usuario\\Documents\\appium-test\\apk\\shooping-cart-appium-demo.apk")
                    .setAppPackage("edu.pe.cibertec.shooping_cart_appium_demo")
                    .setAppActivity("edu.pe.cibertec.shooping_cart_appium_demo.MainActivity")
                    .setNoReset(false);

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723"),
                    options
            );

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}

