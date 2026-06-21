package tests;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginTest {
    public static void main(String[] args) {
        BasePage basePage = new BasePage();
        WebDriver driver = basePage.driver;
        LoginPage loginPage = new LoginPage(driver);

//        Testcase1: valid Login Test
        loginPage.login("admin", "admin123");
        if(driver.getCurrentUrl().contains("dashboard"))
        {
            System.out.println("Valid Login Test Passed");
        } else {
            System.out.println("Valid Login Test Failed");
        }
    }
}

