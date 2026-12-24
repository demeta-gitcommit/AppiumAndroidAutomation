package mobil.pages;

import io.appium.java_client.android.AndroidDriver;
import mobil.base.BasePage;
import org.openqa.selenium.By;

import java.math.BigDecimal;

public class CartPage extends BasePage {

    private static final String CART_SCREEN_TITLE = "My Cart";

    private final By cartTitle = id("productTV");
    private final By emptyTitle = id("noItemTitleTV");
    private final By itemName = id("titleTV");
    private final By itemPrice = id("priceTV");
    private final By itemQuantity = id("noTV");
    private final By totalPrice = id("totalPriceTV");
    private final By itemsLabel = id("itemsTV");
    private final By proceedToCheckoutButton = accessibilityId("Confirms products for checkout");
    private final By goShoppingButton = id("shoppingBt");
    private final By increaseQuantityButton = accessibilityId("Increase item quantity");
    private final By decreaseQuantityButton = accessibilityId("Decrease item quantity");

    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitForCartScreenLoaded() {
        waitUntilAny(visible(emptyTitle), hasText(cartTitle, CART_SCREEN_TITLE));
    }

    public boolean isCartScreenDisplayed() {
        return isVisible(cartTitle, SHORT_WAIT_SECONDS) && CART_SCREEN_TITLE.equals(getText(cartTitle));
    }

    public boolean isCartEmpty() {
        return isVisible(emptyTitle, SHORT_WAIT_SECONDS);
    }

    public String getEmptyCartTitle() {
        return getText(emptyTitle);
    }

    public String getProductName() {
        return getText(itemName);
    }

    public BigDecimal getProductPrice() {
        return parsePrice(getText(itemPrice));
    }

    public String getProductQuantity() {
        return getText(itemQuantity);
    }

    public BigDecimal getTotalPrice() {
        return parsePrice(getText(totalPrice));
    }

    public String getItemsLabel() {
        return getText(itemsLabel);
    }

    public void proceedToCheckout() {
        tap(proceedToCheckoutButton);
    }

    public void goShopping() {
        tap(goShoppingButton);
    }

    public void increaseProductQuantity() {
        tap(increaseQuantityButton);
    }

    public void decreaseProductQuantity() {
        tap(decreaseQuantityButton);
    }

    public void removeProductFromCart(String productName) {
        tap(xpath("//*[@resource-id='" + APP_ID + "titleTV' and @text=\"" + productName + "\"]"
                + "/ancestor::*[@resource-id='" + APP_ID + "infoCL']"
                + "/following-sibling::*[@resource-id='" + APP_ID + "addToCartLL']"
                + "//*[@content-desc='Removes product from cart']"));
    }
}
