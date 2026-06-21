package tests;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.LoginPageFactory;

public class LoginPageFactoryTest {
    public static void main(String[] args) {
        BasePage basePage = new BasePage();
        WebDriver driver = basePage.driver;
        LoginPageFactory LoginPageFactory = new LoginPageFactory(driver);

//        Testcase1: valid Login Test
        LoginPageFactory.login("admin", "admin123");
        if(driver.getCurrentUrl().contains("dashboard"))
        {
            System.out.println("Valid Login Test Passed");
        } else {
            System.out.println("Valid Login Test Failed");
        }
    }
}
