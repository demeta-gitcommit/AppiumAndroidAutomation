package mobil.pages;

import io.appium.java_client.android.AndroidDriver;
import mobil.base.BasePage;
import org.openqa.selenium.By;

public class ProductDetailPage extends BasePage {

    private final By productName = id("productTV");
    private final By productPrice = id("priceTV");
    private final By productDescription = id("descTV");
    private final By highlightsTitle = id("productHeightLightsTV");
    private final By quantity = id("noTV");
    private final By addToCart = accessibilityId("Tap to add product to cart");
    private final By increaseQuantity = accessibilityId("Increase item quantity");
    private final By decreaseQuantity = accessibilityId("Decrease item quantity");

    public ProductDetailPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitForProductDetailScreenLoaded() {
        waitVisible(productName);
        waitVisible(productPrice);
        waitVisible(addToCart);
    }

    public boolean isProductDetailScreenDisplayed() {
        return isVisible(addToCart, SHORT_WAIT_SECONDS);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getProductDescription() {
        scrollToResourceId("descTV");
        return getText(productDescription);
    }

    public boolean hasHighlights() {
        scrollToResourceId("productHeightLightsTV");
        return isVisible(highlightsTitle);
    }

    public int getProductQuantity() {
        return Integer.parseInt(getText(quantity));
    }

    public void increaseProductQuantity() {
        tap(increaseQuantity);
    }

    public void decreaseProductQuantity() {
        tap(decreaseQuantity);
    }

    public void addProductToCart() {
        tap(addToCart);
        waitVisible(id("cartTV"), 8);
    }
}
