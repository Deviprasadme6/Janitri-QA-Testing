package tests;

import base.BaseTest;
import org.testng.annotations.*;
import org.testng.Assert;
import pages.LoginPage;

public class LoginTests extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void pageSetup() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        boolean enabled = loginPage.isLoginButtonEnabled();
        Assert.assertFalse(enabled, "Login button should be disabled when fields are empty");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterEmail("random@email.com");
        loginPage.enterPassword("invalidPass");
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        System.out.println("Error Message: " + error);
        Assert.assertTrue(error.toLowerCase().contains("invalid") || !error.isEmpty());
    }

    @Test
    public void testPasswordMaskedbutton() {
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked by default");
        loginPage.togglePasswordVisibility();
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be unmasked after clicking eye icon");
    }

    @Test
    public void testLoginPageElementsPresence() {
        Assert.assertTrue(loginPage.isLoginElementsPresent(), "All elements should be present on login page");
    }
}
