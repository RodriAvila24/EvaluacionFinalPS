package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @Before("@login")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @After("@login")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta en la pantalla de login")
    public void pantallaLogin() {

        boolean loginVisible = loginPage.isLoginPageDisplayed();

        Assertions.assertTrue(
                loginVisible,
                "ERROR: No estamos en la pantalla de login"
        );
    }

    @When("ingresa el email {string}")
    public void ingresaEmail(String email) {
        loginPage.enterEmail(email);
    }

    @And("ingresa el password {string}")
    public void ingresaPassword(String password) {
        loginPage.enterPassword(password);
    }

    @And("hacer clic en el boton login")
    public void clicLogin() {
        loginPage.clickLoginButton();
    }

    @Then("deberia acceder a la pantalla principal")
    public void validarLoginExitoso() {

        boolean homeVisible = homePage.isHomePageDisplayed();

        Assertions.assertTrue(
                homeVisible,
                "ERROR: No se accedió al Home"
        );
    }

    @Then("deberia ver un mensaje de error")
    public void validarLoginFallido() {

        boolean errorVisible = loginPage.isErrorMessageDisplayed();

        Assertions.assertTrue(
                errorVisible,
                "ERROR: No se mostró mensaje de error"
        );
    }
}
