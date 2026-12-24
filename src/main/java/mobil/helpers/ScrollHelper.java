package mobil.helpers;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mobil.config.ConfigReader;
import org.openqa.selenium.WebElement;

public final class ScrollHelper {

    private ScrollHelper() {
    }

    public static WebElement scrollToText(AndroidDriver driver, String text) {
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
        return driver.findElement(AppiumBy.androidUIAutomator(selector));
    }

    public static WebElement scrollToResourceId(AndroidDriver driver, String resourceId) {
        String fullId = resourceId.contains(":") ? resourceId : ConfigReader.getMobileConfig("app.package") + ":id/" + resourceId;
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().resourceId(\"" + fullId + "\"))";
        return driver.findElement(AppiumBy.androidUIAutomator(selector));
    }
}
