package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isCheckoutButtonVisible() {
        try {
            return driver.findElement(
                    AppiumBy.xpath(
                            "//*[contains(@text,'Checkout') or contains(@text,'Pagar')]"
                    )
            ).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void proceedCheckout() {

        try {
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().textContains(\"Checkout\"))"
                    )
            ).click();
            return;
        } catch (Exception ignored) {}

        try {
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector().textContains(\"Pagar\"))"
                    )
            ).click();
            return;
        } catch (Exception ignored) {}

        try {
            driver.findElement(
                    AppiumBy.xpath(
                            "//*[contains(@text,'Proceder') or contains(@text,'Continuar')]"
                    )
            ).click();
        } catch (Exception e) {
            throw new RuntimeException("El botón Checkout no está visible");
        }
    }

    public void confirmPurchase() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath(
                                "//*[contains(@text,'Confirmar') or " +
                                        "contains(@text,'Finalizar') or " +
                                        "contains(@text,'Comprar')]"
                        )
                )
        ).click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath(
                                    "//*[contains(@text,'Compra') and " +
                                            "(contains(@text,'exitosa') or " +
                                            "contains(@text,'realizada') or " +
                                            "contains(@text,'confirmada'))]"
                            )
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmptyCartMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath(
                                    "//*[contains(@text,'carrito') and " +
                                            "(contains(@text,'vacío') or contains(@text,'vacio'))]"
                            )
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddressRequiredMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath(
                                    "//*[contains(@text,'dirección') or contains(@text,'direccion')]"
                            )
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


}




