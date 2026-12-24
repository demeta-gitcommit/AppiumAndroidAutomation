package mobil.base;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mobil.config.ConfigReader;
import mobil.helpers.ScrollHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected static final String APP_ID = ConfigReader.getMobileConfig("app.package") + ":id/";
    protected static final int SHORT_WAIT_SECONDS = 5;
    private static final int DEFAULT_WAIT_SECONDS = 20;

    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
    }

    protected By id(String id) {
        return AppiumBy.id(id.contains(":") ? id : APP_ID + id);
    }

    protected By accessibilityId(String id) {
        return AppiumBy.accessibilityId(id);
    }

    protected By text(String value) {
        return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + value + "\")");
    }

    protected By xpath(String expression) {
        return AppiumBy.xpath(expression);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitVisible(By locator, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    @SafeVarargs
    protected final void waitUntilAny(ExpectedCondition<?>... conditions) {
        wait.until(ExpectedConditions.or(conditions));
    }

    protected ExpectedCondition<WebElement> visible(By locator) {
        return ExpectedConditions.visibilityOfElementLocated(locator);
    }

    protected ExpectedCondition<Boolean> hasText(By locator, String text) {
        return ExpectedConditions.textToBe(locator, text);
    }

    protected void tap(By locator) {
        waitClickable(locator).click();
    }

    protected void type(By locator, String value) {
        WebElement element = waitClickable(locator);
        element.click();
        element.clear();
        if (value != null && !value.isEmpty()) {
            element.sendKeys(value);
        }
        hideKeyboard();
    }

    protected String getText(By locator) {
        return waitVisible(locator).getText();
    }

    public static BigDecimal parsePrice(String price) {
        return new BigDecimal(price.replace("$", "").trim());
    }

    protected boolean isVisible(By locator) {
        return isVisible(locator, DEFAULT_WAIT_SECONDS);
    }

    protected boolean isVisible(By locator, int timeoutSeconds) {
        try {
            return waitVisible(locator, timeoutSeconds).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void hideKeyboard() {
        try {
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
            }
        } catch (WebDriverException ignored) {
        }
    }

    public void openMenu() {
        tap(accessibilityId("View menu"));
    }

    public void openCart() {
        tap(accessibilityId("View cart"));
    }

    public int cartBadgeCount() {
        List<WebElement> badges = driver.findElements(id("cartTV"));
        if (badges.isEmpty() || !badges.get(0).isDisplayed()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText());
    }

    public void selectMenuItem(String item) {
        tap(text(item));
    }

    public WebElement scrollToText(String text) {
        return ScrollHelper.scrollToText(driver, text);
    }

    public WebElement scrollToResourceId(String resourceId) {
        return ScrollHelper.scrollToResourceId(driver, resourceId);
    }
}
