package mobil.pages;

import io.appium.java_client.android.AndroidDriver;
import mobil.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private static final String LOGIN_MENU_ITEM_TEXT = "Log In";
    private static final String LOCKED_USER_ID = "username2TV";

    private final By username = id("nameET");
    private final By password = id("passwordET");
    private final By loginButton = accessibilityId("Tap to login with given credentials");
    private final By usernameError = id("nameErrorTV");
    private final By passwordError = id("passwordErrorTV");
    private final By loginTitle = id("loginTV");
    private final By firstUsername = id("username1TV");
    private final By firstPassword = id("password1TV");
    private final By lockedUser = id(LOCKED_USER_ID);

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public void waitForLoginScreenLoaded() {
        waitVisible(loginTitle);
        waitVisible(username);
        waitVisible(password);
        waitVisible(loginButton);
    }

    public boolean isLoginScreenDisplayed() {
        return isVisible(loginTitle, SHORT_WAIT_SECONDS);
    }

    public void openFromMenu() {
        openMenu();
        selectMenuItem(LOGIN_MENU_ITEM_TEXT);
        waitForLoginScreenLoaded();
    }

    public void waitUntilLoginScreenClosed() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loginTitle));
    }

    public String getFirstUsernameFromUserList() {
        return getText(firstUsername);
    }

    public String getFirstPasswordFromUserList() {
        return getText(firstPassword);
    }

    public void selectLockedUser() {
        scrollToResourceId(LOCKED_USER_ID);
        tap(lockedUser);
    }

    public void enterUsername(String value) {
        type(username, value);
    }

    public void enterPassword(String value) {
        type(password, value);
    }

    public void tapLogin() {
        tap(loginButton);
    }

    public void login(String username, String password) {
        waitForLoginScreenLoaded();
        enterUsername(username);
        enterPassword(password);
        tapLogin();
    }

    public String geUsernameErrorText() {
        return getText(usernameError);
    }

    public String getPasswordErrorText() {
        return getText(passwordError);
    }

    public boolean isUsernameErrorVisible() {
        return isVisible(usernameError);
    }

    public boolean isPasswordErrorVisible() {
        return isVisible(passwordError);
    }
}
