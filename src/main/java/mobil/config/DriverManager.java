package mobil.config;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static AndroidDriver startDriver() {
        Path apk = ConfigReader.getAppAbsolutePath();
        if (!Files.exists(apk)) {
            throw new IllegalStateException("APK file not found: " + apk);
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.getMobileConfig("platform.name"))
                .setAutomationName(ConfigReader.getMobileConfig("automation.name"))
                .setDeviceName(ConfigReader.getMobileConfig("device.name"))
                .setApp(apk.toString())
                .setAppPackage(ConfigReader.getMobileConfig("app.package"))
                .setAppActivity(ConfigReader.getMobileConfig("app.activity"))
                .setAppWaitActivity(ConfigReader.getMobileConfig("app.wait.activity"))
                .setAutoGrantPermissions(ConfigReader.getMobileConfigAsBoolean("auto.grant.permissions"))
                .setNoReset(ConfigReader.getMobileConfigAsBoolean("no.reset"))
                .setFullReset(ConfigReader.getMobileConfigAsBoolean("full.reset"))
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getMobileConfigAsInt("new.command.timeout")))
                .amend("appium:forceAppLaunch", true)
                .amend("appium:disableWindowAnimation", true);

        String udid = ConfigReader.getMobileConfig("device.udid");
        if (udid != null && !udid.isBlank()) {
            options.setUdid(udid);
        }

        try {
            URL appiumServerUrl = URI.create(ConfigReader.getMobileConfig("appium.server.url")).toURL();
            AndroidDriver driver = new AndroidDriver(appiumServerUrl, options);
            DRIVER.set(driver);
            return driver;
        } catch (IllegalArgumentException | MalformedURLException e) {
            throw new IllegalStateException("Invalid Appium server URL: " + ConfigReader.getMobileConfig("appium.server.url"), e);
        }
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("AndroidDriver has not been initialized.");
        }
        return driver;
    }

    public static void quitDriver() {
        AndroidDriver driver = DRIVER.get();
        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            DRIVER.remove();
        }
    }
}


