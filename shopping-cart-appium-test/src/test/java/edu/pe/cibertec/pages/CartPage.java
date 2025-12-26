package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class CartPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCartDisplayed() {
        try {
            return !wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            AppiumBy.xpath("//*[contains(@text,'Carrito')]")
                    )
            ).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isProductInCart(String productName) {
        try {
            return !wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            AppiumBy.xpath("//android.widget.TextView[@text='" + productName + "']")
                    )
            ).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCartEmpty() {

        try {
            List<WebElement> emptyMessage = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            AppiumBy.xpath("//*[contains(@text,'vacío') or contains(@text,'vacio')]")
                    )
            );
            if (!emptyMessage.isEmpty()) {
                return true;
            }
        } catch (Exception ignored) {
        }

        try {
            List<WebElement> products = driver.findElements(
                    AppiumBy.id("edu.pe.cibertec.shooping_cart:id/cart_item")
            );
            return products.isEmpty();
        } catch (Exception e) {
            return true;
        }
    }

    public boolean isCartPageDisplayed() {
        try {
            return driver.findElement(
                    AppiumBy.xpath(
                            "//*[contains(@text,'Carrito') or contains(@text,'cart')]"
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

}
