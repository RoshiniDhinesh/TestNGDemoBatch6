package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private By UsernameField = By.name("username");
    private By PasswordField = By.name("password");
    private By LoginButton = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToLoginPage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    public void enterUsername(String Username){
        driver.findElement(UsernameField).sendKeys(Username);
    }
    public void enterPassword(String Password){
        driver.findElement(PasswordField).sendKeys(Password);
    }
    public void clickLoginButton() {
        driver.findElement(LoginButton).click();
    }
    public void login(String username, String password) {
        navigateToLoginPage();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
