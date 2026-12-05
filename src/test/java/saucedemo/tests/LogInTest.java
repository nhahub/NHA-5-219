package saucedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogInTest extends BaseTest {

    @Test(priority = 1)
    public void verifyValidLogin() {
        loginPage.login("standard_user", "secret_sauce");
        String actualTitle = waitForVisible(By.className("title")).getText();
        Assert.assertEquals(actualTitle, "Products");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test(priority = 2)
    public void verifyLockedOutUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        String expectedError = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
    }

    @Test(priority = 3)
    public void verifyInvalidCredentials() {
        loginPage.login("invalid_user", "wrong_pass");
        String expectedError = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
    }

    @Test(priority = 4)
    public void verifyEmptyUsername() {
        loginPage.login("", "secret_sauce");
        String expectedError = "Epic sadface: Username is required";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
    }

    @Test(priority = 5)
    public void verifyEmptyPassword() {
        loginPage.login("standard_user", "");
        String expectedError = "Epic sadface: Password is required";
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
    }
    @Test(priority = 6)
    public void Performane_Glitch() {
        loginPage.login("performance_glitch_user", "secret_sauce");
    }
}