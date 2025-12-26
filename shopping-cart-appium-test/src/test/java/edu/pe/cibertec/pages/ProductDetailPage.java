package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProductDetailPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickAddToCart() {
        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"Agregar\")"
                        )
                )
        );
        addButton.click();
    }

    public boolean isProductAddedMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().textContains(\"agregado\")"
                            )
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void goBack() {
        driver.navigate().back();
    }
}

