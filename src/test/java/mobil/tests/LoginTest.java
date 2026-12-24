package mobil.tests;

import mobil.base.BaseTest;
import mobil.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String USERNAME_REQUIRED = "Username is required";
    private static final String PASSWORD_REQUIRED = "Enter Password";
    private static final String LOCKED_USER = "Sorry this user has been locked out.";

    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void loginWithEmptyUsername() {
        loginPage.openFromMenu();
        loginPage.login("", loginPage.getFirstPasswordFromUserList());

        Assert.assertTrue(loginPage.isUsernameErrorVisible(), "Username error is not displayed..");
        Assert.assertEquals(loginPage.geUsernameErrorText(), USERNAME_REQUIRED, "Username required message is incorrect.");
        Assert.assertTrue(loginPage.isLoginScreenDisplayed(), "Login screen should remain visible.");
    }

    @Test
    public void loginWithEmptyPassword() {
        loginPage.openFromMenu();
        loginPage.login(loginPage.getFirstUsernameFromUserList(), "");

        Assert.assertTrue(loginPage.isPasswordErrorVisible(), "Password error is not displayed.");
        Assert.assertEquals(loginPage.getPasswordErrorText(), PASSWORD_REQUIRED, "Password required message is incorrect.");
        Assert.assertTrue(loginPage.isLoginScreenDisplayed(), "Login screen should remain visible.");
    }

    @Test
    public void loginWithValidUserFromList() {
        loginPage.openFromMenu();
        Assert.assertTrue(loginPage.isLoginScreenDisplayed(), "Login screen is not displayed.");

        loginPage.login(loginPage.getFirstUsernameFromUserList(), loginPage.getFirstPasswordFromUserList());
        loginPage.waitUntilLoginScreenClosed();
        Assert.assertFalse(loginPage.isLoginScreenDisplayed(), "Login screen is still displayed after login.");
    }

    @Test
    public void loginWithLockedUserFromList() {
        loginPage.openFromMenu();
        loginPage.selectLockedUser();
        loginPage.tapLogin();

        Assert.assertTrue(loginPage.isPasswordErrorVisible(), "Locked user error is not displayed.");
        Assert.assertEquals(loginPage.getPasswordErrorText(), LOCKED_USER, "Locked user error message is incorrect.");
        Assert.assertTrue(loginPage.isLoginScreenDisplayed(), "Login screen should remain visible.");
    }

}
