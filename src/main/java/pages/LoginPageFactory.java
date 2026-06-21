package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {
    private WebDriver driver;

    @FindBy(name = "username")
    WebElement UsernameField;

    @FindBy(name = "password")
    WebElement PasswordField;

    @FindBy(css = "button[type='submit']")
    WebElement LoginButton;

    public LoginPageFactory(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void navigateToLoginPage() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    public void enterUsername(String Username){
       UsernameField.sendKeys(Username);
    }
    public void enterPassword(String Password){
        PasswordField.sendKeys(Password);
    }
    public void clickLoginButton() {
        LoginButton.click();
    }
    public void login(String username, String password) {
        navigateToLoginPage();
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

}
