package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class CatalogPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductListDisplayed() {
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

    public void searchProduct(String name) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.className("android.widget.EditText")
                )
        ).sendKeys(name);
    }

    public List<WebElement> getProductsByName(String text) {
        return driver.findElements(
                AppiumBy.xpath("//android.widget.TextView[contains(@text,'" + text + "')]")
        );
    }

    public void filterByCategory(String category) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Todos']")
                )
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']")
                )
        ).click();
    }

    public List<WebElement> getProductsByCategory(String category) {
        return driver.findElements(
                AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']")
        );
    }
}



