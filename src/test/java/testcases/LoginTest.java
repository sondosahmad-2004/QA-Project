
package testcases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import io.qameta.allure.Description;

public class LoginTest extends BaseTest {

    @Test
    @Description("Verify successful login to CURA Healthcare Service")

    public void validLoginTest() {

        LoginPage login = new LoginPage(driver);

        // Click Make Appointment
        login.clickMakeAppointment();

        // Enter Username
        login.enterUsername("John Doe");

        // Enter Password
        login.enterPassword("ThisIsNotAPassword");

        // Click Login
        login.clickLogin();

     // Wait until appointment page loads
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean loginSuccess = wait.until(
            ExpectedConditions.urlContains("#appointment")
        );

        System.out.println("Current URL: " + driver.getCurrentUrl());

        Assert.assertTrue(loginSuccess, "Login Failed!");
    }
}
