package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ShippingPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ShippingPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void enterAddress(String address) {

        try {
            List<WebElement> inputs = driver.findElements(
                    AppiumBy.className("android.widget.EditText")
            );

            if (inputs.isEmpty()) {
                return;
            }

            WebElement addressInput = inputs.get(0);
            addressInput.click();
            addressInput.clear();
            addressInput.sendKeys(address);

        } catch (Exception e) {
            throw new RuntimeException("No se pudo ingresar la dirección", e);
        }
    }

    public void enterAddress() {
        enterAddress("Av. Lima 123");
    }

    public void confirmPurchase() {
        try {
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().textContains(\"Confirmar\"))"
                    )
            ).click();
            return;
        } catch (Exception ignored) {}

        try {
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().textContains(\"Finalizar\"))"
                    )
            ).click();
        } catch (Exception ignored) {
        }
    }
}




