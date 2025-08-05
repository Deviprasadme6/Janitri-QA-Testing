package pages;

import org.openqa.selenium.*;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By userIdField = By.id("email");
    private By passwordField = By.id("password");
    private By loginButton = By.xpath("//button[contains(text(),'Login')]");
    private By passwordEyeIcon = By.cssSelector("svg[data-testid='VisibilityIcon']");
    private By errorMsg = By.cssSelector(".MuiFormHelperText-root");

    public void enterEmail(String email) {
        driver.findElement(userIdField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public boolean isPasswordMasked() {
        String type = driver.findElement(passwordField).getAttribute("type");
        return type.equals("password");
    }

    public void togglePasswordVisibility() {
        driver.findElement(passwordEyeIcon).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }

    public boolean isLoginElementsPresent() {
        return driver.findElement(userIdField).isDisplayed() &&
               driver.findElement(passwordField).isDisplayed() &&
               driver.findElement(loginButton).isDisplayed() &&
               driver.findElement(passwordEyeIcon).isDisplayed();
    }
}
