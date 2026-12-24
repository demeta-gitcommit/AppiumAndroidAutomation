package mobil.tests;

import mobil.base.BaseTest;
import mobil.pages.ProductDetailPage;
import mobil.pages.ProductsPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

import static mobil.config.ConfigReader.getTestData;

public class ProductTest extends BaseTest {

    private static final String PRODUCT_SCREEN_TITLE_TEXT = "Products";
    private static final int MIN_PRODUCTS = 4;
    private static final String SORT_NAME_ASC = "Ascending order by name";
    private static final String SORT_NAME_DESC = "Descending order by name";
    private static final String SORT_PRICE_ASC = "Ascending order by price";
    private static final String SORT_PRICE_DESC = "Descending order by price";

    private ProductsPage productsPage;
    private ProductDetailPage productDetailPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        productsPage = new ProductsPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        productsPage.waitForProductScreenLoaded();
    }

    @Test
    public void verifyProductScreenFields() {
        Assert.assertTrue(productsPage.isProductScreenDisplayed(), "Product screen is not displayed.");
        Assert.assertEquals(productsPage.getProductScreenTitle(), PRODUCT_SCREEN_TITLE_TEXT, "Product screen title is incorrect.");

        List<WebElement> productNames = productsPage.getProductNames();
        List<WebElement> productPrices = productsPage.getProductPrices();

        Assert.assertTrue(productNames.size() >= MIN_PRODUCTS, "Not enough products are displayed. Count: " + productNames.size());
        Assert.assertEquals(productNames.size(), productPrices.size(), "Product names and prices sizes do not match.");

        productNames.forEach(name -> Assert.assertFalse(name.getText().isBlank(), "Product name is empty."));
        productPrices.forEach(price -> {
            Assert.assertFalse(price.getText().isBlank(), "Product price is empty.");
            Assert.assertTrue(price.getText().startsWith("$"), "Product price has an invalid currency: " + price.getText());
        });

        Assert.assertTrue(productsPage.isProductDisplayed(getTestData("backpack.name")), "Sauce Labs Backpack is not displayed on the product screen.");
        Assert.assertEquals(productsPage.getProductPrice(getTestData("backpack.name")), getTestData("backpack.price"), "Sauce Labs Backpack price is incorrect");
    }

    @Test
    public void verifyProductDetailScreenFields() {
        productsPage.openProduct(getTestData("backpack.name"));
        productDetailPage.waitForProductDetailScreenLoaded();

        Assert.assertTrue(productDetailPage.isProductDetailScreenDisplayed(), "Product detail screen is not displayed.");
        Assert.assertEquals(productDetailPage.getProductName(), getTestData("backpack.name"), "Product detail screen name is incorrect.");
        Assert.assertEquals(productDetailPage.getProductPrice(), getTestData("backpack.price"), "Product detail screen price is incorrect.");
        Assert.assertTrue(productDetailPage.hasHighlights(), "Product highlights are not displayed.");
        Assert.assertEquals(productDetailPage.getProductDescription(), getTestData("backpack.description"), "Product detail screen description is incorrect.");
    }

    @Test
    public void verifyProductQuantity() {
        productsPage.openProduct(getTestData("backpack.name"));
        productDetailPage.waitForProductDetailScreenLoaded();

        Assert.assertEquals(productDetailPage.getProductQuantity(), 1, "Default quantity is not 1.");
        productDetailPage.increaseProductQuantity();
        Assert.assertEquals(productDetailPage.getProductQuantity(), 2, "Quantity is not 2 after increase.");
        productDetailPage.decreaseProductQuantity();
        Assert.assertEquals(productDetailPage.getProductQuantity(), 1, "Quantity is not 1 after decrease.");
    }

    @Test
    public void verifyProductsSortedByNameAscending() {
        productsPage.sortByOption(SORT_NAME_ASC);
        Assert.assertEquals(productsPage.getFirstProductName(), getTestData("backpack.name"),
                "Sauce Labs Backpack is not the first product after sorting by name A-Z.");
    }

    @Test
    public void verifyProductsSortedByNameDescending() {
        productsPage.sortByOption(SORT_NAME_DESC);
        Assert.assertTrue(
                productsPage.getFirstProductName().startsWith(getTestData("test.tshirt.name")),
                "T-Shirt is not the first product after sorting by name Z-A.");
    }

    @Test
    public void verifyProductsSortedByPriceAscending() {
        productsPage.sortByOption(SORT_PRICE_ASC);
        Assert.assertEquals(productsPage.getFirstProductName(), getTestData("onesie.name"),
                "Sauce Labs Onesie is not the first product after sorting by price.");
        Assert.assertEquals(productsPage.getFirstProductPrice(), getTestData("onesie.price"),
                "Sauce Labs Onesie price is incorrect.");
    }

    @Test
    public void verifyProductsSortedByPriceDescending() {
        productsPage.sortByOption(SORT_PRICE_DESC);
        Assert.assertTrue(
                productsPage.getFirstProductName().startsWith(getTestData("fleece.name")),
                "Sauce Labs Fleece Jacket is not the first product after sorting by price.");
        Assert.assertEquals(productsPage.getFirstProductPrice(), getTestData("fleece.price"),
                "Sauce Labs Fleece Jacket price is incorrect.");
    }
}