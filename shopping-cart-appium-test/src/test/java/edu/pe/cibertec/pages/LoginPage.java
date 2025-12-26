package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private WebElement emailInput() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                        )
                )
        );
    }

    private WebElement passwordInput() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                        )
                )
        );
    }

    private WebElement loginButton() {
        return wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.Button\").instance(1)"
                        )
                )
        );
    }

    public void enterEmail(String email) {
        emailInput().click();
        emailInput().clear();
        emailInput().sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordInput().click();
        passwordInput().clear();
        passwordInput().sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton().click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isLoginPageDisplayed() {
        try {
            return emailInput().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,'Error')]")
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}



