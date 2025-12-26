package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private AndroidDriver driver;   // ✅ FALTABA ESTO
    private WebDriverWait wait;

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;       // ✅ Y ESTO
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProfileMenu() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Perfil']")
                )
        ).click();
    }

    public void logout() {

        boolean logoutClicked = false;

        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.accessibilityId("Cerrar sesión")
            )).click();
            logoutClicked = true;
        } catch (Exception ignored) {}

        if (!logoutClicked) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.ImageButton[@content-desc]")
                )).click();
                logoutClicked = true;
            } catch (Exception ignored) {}
        }

        if (!logoutClicked) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.Toolbar//android.widget.ImageButton")
                )).click();
                logoutClicked = true;
            } catch (Exception ignored) {}
        }

        if (!logoutClicked) {
            throw new RuntimeException("No se encontró el botón de cerrar sesión (ícono)");
        }

        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath("//android.widget.TextView[contains(@text,'cerrar')]")
            )).click();
        } catch (Exception e) {
            throw new RuntimeException("No se pudo confirmar el cierre de sesión");
        }
    }


}

