package mobil.pages;

import io.appium.java_client.android.AndroidDriver;
import mobil.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends BasePage {

    private static final String PRODUCT_SCREEN_TITLE_TEXT = "Products";

    private final By title = id("productTV");
    private final By productList = accessibilityId("Displays all products of catalog");
    private final By names = id("titleTV");
    private final By prices = id("priceTV");
    private final By images = accessibilityId("Product Image");
    private final By sortButton = accessibilityId("Shows current sorting order and displays available sorting options");

    public ProductsPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitForProductScreenLoaded() {
        waitVisible(title);
        waitVisible(productList);
        waitVisible(names);
    }

    public boolean isProductScreenDisplayed() {
        return isVisible(title, SHORT_WAIT_SECONDS) && PRODUCT_SCREEN_TITLE_TEXT.equals(getText(title));
    }

    public String getProductScreenTitle() {
        return getText(title);
    }

    public List<WebElement> getProductNames() {
        waitVisible(names);
        return driver.findElements(names);
    }

    public List<WebElement> getProductPrices() {
        waitVisible(prices);
        return driver.findElements(prices);
    }

    public boolean isProductDisplayed(String name) {
        return getProductNames().stream().anyMatch(el -> name.equals(el.getText()));
    }

    public String getProductPrice(String name) {
        List<WebElement> nameList = getProductNames();
        List<WebElement> priceList = getProductPrices();
        for (int i = 0; i < nameList.size(); i++) {
            if (name.equals(nameList.get(i).getText()) && i < priceList.size()) {
                return priceList.get(i).getText();
            }
        }
        scrollToText(name);
        nameList = driver.findElements(names);
        priceList = driver.findElements(prices);
        for (int i = 0; i < nameList.size(); i++) {
            if (name.equals(nameList.get(i).getText()) && i < priceList.size()) {
                return priceList.get(i).getText();
            }
        }
        throw new IllegalStateException("Product not found: " + name);
    }

    public void openFirstProduct() {
        waitForProductScreenLoaded();
        List<WebElement> productImages = driver.findElements(images);
        if (productImages.isEmpty()) {
            throw new IllegalStateException("No products visible.");
        }
        productImages.get(0).click();
    }

    public void openProduct(String name) {
        waitForProductScreenLoaded();
        if (!isProductDisplayed(name)) {
            scrollToText(name);
        }
        List<WebElement> nameList = driver.findElements(names);
        List<WebElement> imageList = driver.findElements(images);
        for (int i = 0; i < nameList.size() && i < imageList.size(); i++) {
            if (name.equals(nameList.get(i).getText())) {
                imageList.get(i).click();
                return;
            }
        }
        throw new IllegalStateException("Unable to open product: " + name);
    }

    public String getFirstProductName() {
        return getProductNames().get(0).getText();
    }

    public String getFirstProductPrice() {
        return getProductPrices().get(0).getText();
    }

    public void sortByOption(String option) {
        tap(sortButton);
        tap(accessibilityId(option));
        waitForProductScreenLoaded();
    }
}
