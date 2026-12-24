package mobil.helpers;

import mobil.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotHelper {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private ScreenshotHelper() {
    }

    public static Path capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }
        try {
            Path directory = Path.of(ConfigReader.getMobileConfig("screenshot.dir")).toAbsolutePath();
            Files.createDirectories(directory);
            Path destination = directory.resolve(fileName(testName) + "-" + DATE_FORMAT.format(LocalDateTime.now()) + ".png");
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(destination, screenshot);
            return destination;
        } catch (IOException | RuntimeException e) {
            System.err.println("Unable to capture screenshot for " + testName + ": " + e.getMessage());
            return null;
        }
    }

    private static String fileName(String testName) {
        return testName.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
