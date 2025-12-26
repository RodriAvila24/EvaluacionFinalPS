package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CartSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;

    @Before("@cart")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
    }

    @After("@cart")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    @Given("el usuario inicia sesion con credenciales validas")
    public void elUsuarioIniciaSesionConCredencialesValidas() {

        if (loginPage.isLoginPageDisplayed()) {
            loginPage.login("admin@test.com", "123456");
        }

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se accedió al Home después del login"
        );
    }





    @Given("el usuario esta en la pantalla principal")
    public void elUsuarioEstaEnHome() {
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No estamos en Home"
        );
    }

    @When("el usuario selecciona el producto {string}")
    public void elUsuarioSeleccionaProducto(String productName) {
        homePage.clickProduct(productName);
    }

    @And("el usuario hace clic en agregar al carrito")
    public void agregarProductoCarrito() {
        productDetailPage.clickAddToCart();
    }

    @Then("el usuario deberia ver el mensaje de confirmacion")
    public void validarMensajeConfirmacion() {
        Assertions.assertTrue(
                productDetailPage.isProductAddedMessageDisplayed(),
                "ERROR: No se mostró mensaje de confirmación"
        );
    }

    @And("el usuario regresa a la pantalla principal")
    public void regresarHome() {
        productDetailPage.goBack();
    }

    @When("el usuario navega al carrito")
    public void navegarAlCarrito() {
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
    }

    @Then("el usuario deberia ver el producto {string} en el carrito")
    public void validarProductoEnCarrito(String productName) {
        Assertions.assertTrue(
                cartPage.isProductInCart(productName),
                "ERROR: Producto no está en el carrito"
        );
    }

    @Then("el usuario deberia ver el mensaje de carrito vacio")
    public void validarCarritoVacio() {
        Assertions.assertTrue(
                cartPage.isCartEmpty(),
                "ERROR: El carrito no está vacío"
        );
    }
}



