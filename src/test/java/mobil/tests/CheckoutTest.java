package mobil.tests;

import mobil.base.BaseTest;
import mobil.pages.CartPage;
import mobil.pages.CheckoutPage;
import mobil.pages.LoginPage;
import mobil.pages.ProductDetailPage;
import mobil.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static mobil.config.ConfigReader.getTestData;

public class CheckoutTest extends BaseTest {

    private static final String CONFIRMATION_TITLE = "Checkout Complete";
    private static final String THANK_YOU = "Thank you for your order";
    private static final String ORDER_MESSAGE = "Your new swag is on its way";

    private ProductsPage productsPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        productsPage = new ProductsPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);
        checkoutPage = new CheckoutPage(driver);
        productsPage.waitForProductScreenLoaded();
    }

    @Test
    public void verifySuccessfulCheckout() {
        productsPage.openProduct(getTestData("backpack.name"));
        productDetailPage.waitForProductDetailScreenLoaded();
        productDetailPage.addProductToCart();
        productsPage.openCart();
        cartPage.waitForCartScreenLoaded();
        cartPage.proceedToCheckout();

        if (loginPage.isLoginScreenDisplayed()) {
            loginPage.login(loginPage.getFirstUsernameFromUserList(), loginPage.getFirstPasswordFromUserList());
        }

        checkoutPage.waitForShippingScreenLoaded();
        Assert.assertTrue(checkoutPage.isShippingScreenDisplayed(), "Shipping screen is not displayed.");

        checkoutPage.fillShippingAddress(
                getTestData("full.name"),
                getTestData("address.line1"),
                getTestData("city"),
                getTestData("zip"),
                getTestData("country")
        );
        checkoutPage.continueToPayment();

        Assert.assertTrue(checkoutPage.isPaymentScreenDisplayed(), "Payment screen is not displayed.");
        checkoutPage.fillPayment(
                getTestData("full.name"),
                getTestData("card.number"),
                getTestData("expiration.date"),
                getTestData("security.code")
        );
        checkoutPage.continueToReview();

        Assert.assertTrue(checkoutPage.isOrderReviewScreenDisplayed(), "Order review screen is not displayed.");
        Assert.assertEquals(checkoutPage.getReviewName(), getTestData("full.name"), "Review name is incorrect.");
        Assert.assertEquals(checkoutPage.getReviewAddress(), getTestData("address.line1"), "Review address is incorrect.");

        checkoutPage.placeOrder();
        checkoutPage.waitForConfirmationScreenLoaded();

        Assert.assertTrue(checkoutPage.isConfirmationScreenDisplayed(), "Order confirmation screen is not displayed.");
        Assert.assertEquals(checkoutPage.getConfirmationTitle(), CONFIRMATION_TITLE, "Confirmation title is incorrect.");
        Assert.assertEquals(checkoutPage.getThankYouMessage(), THANK_YOU, "Thank you message is incorrect.");
        Assert.assertEquals(checkoutPage.getOrderMessage(), ORDER_MESSAGE, "Order message is incorrect.");
    }
}
