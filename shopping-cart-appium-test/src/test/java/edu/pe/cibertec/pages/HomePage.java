package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class HomePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isHomePageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='Productos']")
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public void clickProduct(String productName) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='" + productName + "']")
                )
        ).click();
    }

    public void clickCartTab() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//*[contains(@text,'Carrito')]")
                )
        ).click();
    }
}



