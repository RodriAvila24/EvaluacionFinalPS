package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutSteps {

    private ProfilePage profilePage;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        AndroidDriver driver = AppiumConfig.getDriver();
        profilePage = new ProfilePage(driver);
        loginPage = new LoginPage(driver);
    }

    @When("hace clic en el menu de usuario")
    public void abreMenu() {
        profilePage.openProfileMenu();
    }

    @When("hace clic en cerrar sesion")
    public void cerrarSesion() {
        profilePage.logout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void validarLogout() {

        AndroidDriver driver = AppiumConfig.getDriver();

        boolean sesionCerrada = false;

        try {
            if (loginPage.isLoginPageDisplayed()) {
                sesionCerrada = true;
            }
        } catch (Exception ignored) {}

        if (!sesionCerrada) {
            try {
                driver.findElement(
                        io.appium.java_client.AppiumBy.xpath("//android.widget.TextView[@text='Perfil']")
                );
            } catch (Exception e) {
                // No existe Perfil → sesión cerrada
                sesionCerrada = true;
            }
        }

        if (!sesionCerrada) {
            try {
                driver.navigate().back();
                sesionCerrada = loginPage.isLoginPageDisplayed();
            } catch (Exception ignored) {}
        }

        Assertions.assertTrue(
                sesionCerrada,
                "La sesión no se cerró correctamente"
        );
    }

}


