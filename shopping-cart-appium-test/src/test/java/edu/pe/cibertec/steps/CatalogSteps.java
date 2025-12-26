package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AndroidDriver driver;
    private CatalogPage catalogPage;
    private HomePage homePage;
    private LoginPage loginPage;

    @Before
    public void setUp() {
        driver = AppiumConfig.getDriver();
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
        loginPage = new LoginPage(driver);
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado() {

        if (loginPage.isLoginPageDisplayed()) {
            loginPage.login("admin@test.com", "123456");
        }

        Assertions.assertTrue(
                catalogPage.isProductListDisplayed(),
                "El usuario no logró iniciar sesión o no se mostró el catálogo"
        );
    }

    @When("navega al catalogo de productos")
    public void navegaCatalogo() {
        Assertions.assertTrue(
                catalogPage.isProductListDisplayed(),
                "No se mostró el catálogo de productos"
        );
    }

    @Given("que el usuario esta en el catalogo")
    public void usuarioEnCatalogo() {

        if (loginPage.isLoginPageDisplayed()) {
            loginPage.login("admin@test.com", "123456");
        }

        Assertions.assertTrue(
                catalogPage.isProductListDisplayed(),
                "No se pudo acceder al catálogo de productos"
        );
    }

    @When("busca el producto {string}")
    public void buscaProducto(String producto) {
        catalogPage.searchProduct(producto);
    }

    @When("filtra los productos por la categoria {string}")
    public void filtraCategoria(String categoria) {
        catalogPage.filterByCategory(categoria);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void verListaProductos() {
        Assertions.assertTrue(
                catalogPage.isProductListDisplayed(),
                "No se muestra la lista de productos"
        );
    }

    @Then("deberia ver productos que contengan {string}")
    public void validarBusqueda(String texto) {
        Assertions.assertFalse(
                catalogPage.getProductsByName(texto).isEmpty(),
                "No se encontraron productos con el texto buscado"
        );
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void validarCategoria(String categoria) {
        Assertions.assertFalse(
                catalogPage.getProductsByCategory(categoria).isEmpty(),
                "No se encontraron productos de la categoría seleccionada"
        );
    }
}
