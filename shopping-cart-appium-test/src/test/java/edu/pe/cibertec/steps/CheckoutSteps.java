package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;

    @Before("@checkout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }


    @Given("que el usuario tiene productos en el carrito")
    public void que_el_usuario_tiene_productos_en_el_carrito() {

        if (loginPage.isLoginPageDisplayed()) {
            loginPage.login("admin@test.com", "123456");
        }

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "No se pudo acceder al Home después del login"
        );

        homePage.clickProduct("Laptop HP Pavilion");
        productDetailPage.clickAddToCart();
        productDetailPage.goBack();

        homePage.clickCartTab();

        Assertions.assertTrue(
                cartPage.isProductInCart("Laptop HP Pavilion"),
                "El carrito no contiene productos"
        );
    }

    @Given("que el usuario tiene el carrito vacio")
    public void que_el_usuario_tiene_el_carrito_vacio() {

        if (loginPage.isLoginPageDisplayed()) {
            loginPage.login("admin@test.com", "123456");
        }

        homePage.clickCartTab();

        Assertions.assertTrue(
                cartPage.isCartEmpty(),
                "El carrito no está vacío"
        );
    }

    @When("procede al checkout")
    public void procede_al_checkout() {

        homePage.clickCartTab();

        Assertions.assertTrue(
                cartPage.isCartPageDisplayed(),
                "No se pudo acceder a la pantalla del carrito"
        );

        checkoutPage.proceedCheckout();
    }

    @When("intenta proceder al checkout")
    public void intenta_proceder_al_checkout() {
        checkoutPage.proceedCheckout();
    }

    @When("ingresa los datos de envio")
    public void ingresa_los_datos_de_envio() {
        shippingPage.enterAddress("Av. Lima 123");
    }

    @And("confirma la compra")
    public void confirma_la_compra() {

        try {
            driver.findElement(
                    io.appium.java_client.AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollToEnd(3)"
                    )
            );
        } catch (Exception ignored) {}

        try {
            var inputs = driver.findElements(
                    io.appium.java_client.AppiumBy.className("android.widget.EditText")
            );

            for (var input : inputs) {
                String hint = input.getText().toLowerCase();

                if (hint.contains("tarjeta") || hint.contains("card")) {
                    input.clear();
                    input.sendKeys("4111111111111111");
                } else if (hint.contains("mm") || hint.contains("exp")) {
                    input.clear();
                    input.sendKeys("12/28");
                } else if (hint.contains("cvv") || hint.contains("cvc")) {
                    input.clear();
                    input.sendKeys("123");
                }
            }
        } catch (Exception ignored) {}

        shippingPage.confirmPurchase();
    }


    @Then("deberia ver el mensaje de compra existosa")
    public void deberia_ver_el_mensaje_de_compra_existosa() {
        Assertions.assertTrue(
                checkoutPage.isSuccessMessageDisplayed(),
                "No se mostró el mensaje de compra exitosa"
        );
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberia_ver_mensaje_de_carrito_vacio() {
        Assertions.assertTrue(
                checkoutPage.isEmptyCartMessageDisplayed(),
                "No se mostró el mensaje de carrito vacío"
        );
    }

    @Then("deberia ver mensaje de direccion requerida")
    public void deberia_ver_mensaje_de_direccion_requerida() {
        Assertions.assertTrue(
                checkoutPage.isAddressRequiredMessageDisplayed(),
                "No se mostró el mensaje de dirección requerida"
        );
    }
}

