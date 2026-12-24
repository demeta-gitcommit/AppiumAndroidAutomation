package mobil.pages;

import io.appium.java_client.android.AndroidDriver;
import mobil.base.BasePage;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private static final String SHIPPING_SCREEN_TITLE = "Enter a shipping address";

    private final By checkoutTitle = id("checkoutTitleTV");
    private final By shippingTitle = id("enterShippingAddressTV");
    private final By fullName = id("fullNameET");
    private final By address1 = id("address1ET");
    private final By cityField = id("cityET");
    private final By zipField = id("zipET");
    private final By countryField = id("countryET");
    private final By toPayment = accessibilityId("Saves user info for checkout");

    private final By paymentTitle = id("enterPaymentMethodTV");
    private final By cardName = id("nameET");
    private final By cardNumber = id("cardNumberET");
    private final By expirationDate = id("expirationDateET");
    private final By securityCode = id("securityCodeET");
    private final By reviewOrder = accessibilityId("Saves payment info and launches screen to review checkout data");

    private final By reviewTitle = id("enterShippingAddressTV");
    private final By reviewFullName = id("fullNameTV");
    private final By reviewAddress = id("addressTV");
    private final By placeOrder = accessibilityId("Completes the process of checkout");
    private final By totalAmount = id("totalAmountTV");

    private final By completeTitle = id("completeTV");
    private final By thankYou = id("thankYouTV");
    private final By orderMessage = id("swagTV");
    private final By continueShopping = accessibilityId("Tap to open catalog");

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitForShippingScreenLoaded() {
        waitVisible(checkoutTitle);
        waitVisible(shippingTitle);
        waitVisible(fullName);
    }

    public boolean isShippingScreenDisplayed() {
        return isVisible(shippingTitle, SHORT_WAIT_SECONDS) && SHIPPING_SCREEN_TITLE.equals(getText(shippingTitle));
    }

    public void fillShippingAddress(String name, String address, String city, String zip, String country) {
        type(fullName, name);
        type(address1, address);
        scrollToResourceId("cityET");
        type(cityField, city);
        scrollToResourceId("zipET");
        type(zipField, zip);
        scrollToResourceId("countryET");
        type(countryField, country);
    }

    public void continueToPayment() {
        scrollToResourceId("paymentBtn");
        tap(toPayment);
    }

    public boolean isPaymentScreenDisplayed() {
        return isVisible(paymentTitle, SHORT_WAIT_SECONDS);
    }

    public void fillPayment(String name, String number, String expiration, String cvv) {
        waitVisible(paymentTitle);
        type(cardName, name);
        scrollToResourceId("cardNumberET");
        type(cardNumber, number);
        scrollToResourceId("expirationDateET");
        type(expirationDate, expiration);
        scrollToResourceId("securityCodeET");
        type(securityCode, cvv);
    }

    public void continueToReview() {
        scrollToResourceId("paymentBtn");
        tap(reviewOrder);
    }

    public boolean isOrderReviewScreenDisplayed() {
        return isVisible(reviewTitle, SHORT_WAIT_SECONDS) && "Review your order".equals(getText(reviewTitle));
    }

    public String getReviewName() {
        return getText(reviewFullName);
    }

    public String getReviewAddress() {
        return getText(reviewAddress);
    }

    public void waitForConfirmationScreenLoaded() {
        waitVisible(completeTitle);
        waitVisible(thankYou);
    }

    public boolean isConfirmationScreenDisplayed() {
        return isVisible(completeTitle, SHORT_WAIT_SECONDS) && "Checkout Complete".equals(getText(completeTitle));
    }

    public String getConfirmationTitle() {
        return getText(completeTitle);
    }

    public String getThankYouMessage() {
        return getText(thankYou);
    }

    public String getOrderMessage() {
        return getText(orderMessage);
    }

    public void placeOrder() {
        tap(placeOrder);
    }

}
