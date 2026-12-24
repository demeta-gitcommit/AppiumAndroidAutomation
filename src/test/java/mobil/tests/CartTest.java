package mobil.tests;

import mobil.base.BaseTest;
import mobil.pages.CartPage;
import mobil.pages.ProductDetailPage;
import mobil.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;

import static mobil.base.BasePage.parsePrice;
import static mobil.config.ConfigReader.getTestData;

public class CartTest extends BaseTest {

    private static final String EMPTY_CART = "No Items";
    private static final String TWO_ITEMS = "2 Items";

    private ProductsPage productsPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        productsPage = new ProductsPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        productsPage.waitForProductScreenLoaded();
    }

    @Test
    public void verifyAddingFirstProductToCart() {
        String name = productsPage.getFirstProductName();
        String price = productsPage.getFirstProductPrice();

        productsPage.openFirstProduct();
        productDetailPage.waitForProductDetailScreenLoaded();
        Assert.assertEquals(productDetailPage.getProductName(), name, "Product name does not match.");
        Assert.assertEquals(productDetailPage.getProductPrice(), price, "Product price does not match.");

        int initialCartCount = productsPage.cartBadgeCount();
        productDetailPage.addProductToCart();
        Assert.assertEquals(productsPage.cartBadgeCount(), initialCartCount + 1,
                "Cart badge count did not increase by 1.");

        productsPage.openCart();
        cartPage.waitForCartScreenLoaded();
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart is empty.");
        Assert.assertEquals(cartPage.getProductName(), name, "Cart product name is incorrect.");
        Assert.assertEquals(cartPage.getProductPrice(), parsePrice(price), "Cart product price is incorrect.");
        Assert.assertEquals(cartPage.getProductQuantity(), "1", "Cart quantity is not 1.");
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getProductPrice(), "Cart total is incorrect.");
    }

    @Test
    public void verifyAddingProductToCart() {
        productsPage.openProduct(getTestData("backpack.name"));
        productDetailPage.waitForProductDetailScreenLoaded();
        Assert.assertEquals(productDetailPage.getProductQuantity(), 1, "Default quantity is not 1.");

        int initialCartCount = productsPage.cartBadgeCount();
        productDetailPage.addProductToCart();
        Assert.assertEquals(productsPage.cartBadgeCount(), initialCartCount + 1, "Cart badge count did not increase by 1.");

        productsPage.openCart();
        cartPage.waitForCartScreenLoaded();

        Assert.assertTrue(cartPage.isCartScreenDisplayed(), "Cart screen is not displayed.");
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart is empty.");
        Assert.assertEquals(cartPage.getProductName(), getTestData("backpack.name"), "Cart product name is incorrect.");
        Assert.assertEquals(cartPage.getProductPrice(), parsePrice(getTestData("backpack.price")), "Cart product price is incorrect.");
        Assert.assertEquals(cartPage.getProductQuantity(), "1", "Cart quantity is not 1.");
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getProductPrice(), "Cart total is incorrect.");
    }

    @Test
    public void verifyEmptyCart() {
        productsPage.openCart();
        cartPage.waitForCartScreenLoaded();
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart is not empty.");
        Assert.assertEquals(cartPage.getEmptyCartTitle(), EMPTY_CART, "Empty cart title is incorrect.");

        cartPage.goShopping();
        productsPage.waitForProductScreenLoaded();
        Assert.assertTrue(productsPage.isProductScreenDisplayed(), "Products screen is not displayed after clicking Go Shopping.");

    }

    @Test
    public void verifyAddingProductWithIncreasedQuantity() {
        productsPage.openProduct(getTestData("backpack.name"));
        productDetailPage.waitForProductDetailScreenLoaded();
        productDetailPage.increaseProductQuantity();
        Assert.assertEquals(productDetailPage.getProductQuantity(), 2, "Product quantity is not 2.");

        productDetailPage.addProductToCart();
        Assert.assertEquals(productsPage.cartBadgeCount(), 2, "Cart badge count did not increase by 2.");

        productsPage.openCart();
        cartPage.waitForCartScreenLoaded();
        Assert.assertEquals(cartPage.getProductName(), getTestData("backpack.name"), "Cart product name is incorrect.");
        Assert.assertEquals(cartPage.getProductQuantity(), "2", "Cart quantity is not 2.");
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getProductPrice().multiply(BigDecimal.TWO),
                "Cart total is incorrect.");
        Assert.assertEquals(cartPage.getItemsLabel(), TWO_ITEMS, "Items label is incorrect.");
    }

    @Test
    public void verifyCartQuantityAndRemoveItem() {
        productsPage.openProduct(getTestData("backpack.name"));
        productDetailPage.waitForProductDetailScreenLoaded();
        productDetailPage.addProductToCart();
        productsPage.openCart();
        cartPage.waitForCartScreenLoaded();

        cartPage.increaseProductQuantity();
        Assert.assertEquals(cartPage.getProductQuantity(), "2", "Cart quantity is not 2.");
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getProductPrice().multiply(BigDecimal.TWO),
                "Cart total is incorrect after increasing quantity.");

        cartPage.decreaseProductQuantity();
        Assert.assertEquals(cartPage.getProductQuantity(), "1", "Cart quantity is not 1.");
        Assert.assertEquals(cartPage.getTotalPrice(), cartPage.getProductPrice(),
                "Cart total is incorrect after decreasing quantity.");

        cartPage.removeProductFromCart(getTestData("backpack.name"));
        Assert.assertEquals(cartPage.getEmptyCartTitle(), EMPTY_CART, "Empty cart title is incorrect.");
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart is not empty after removing the item.");
        Assert.assertEquals(productsPage.cartBadgeCount(), 0, "Cart badge count is not 0.");
    }
}
