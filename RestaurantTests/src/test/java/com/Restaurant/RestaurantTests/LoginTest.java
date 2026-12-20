
package com.Restaurant.RestaurantTests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseRestaurantTest {

    @Test(priority = 1)
    public void verifyLoginButton() {

        boolean result = driver.findElement(
            By.id("loginBtn")
        ).isDisplayed();

        Assert.assertTrue(result, "Login button is not displayed");

        System.out.println("Login button verified successfully");
    }

    @Test(priority = 2)
    public void loginSuccessfully() {

        // Register a new account first
        driver.findElement(By.id("registerBtn")).click();

        driver.findElement(By.id("regName"))
              .sendKeys("Janavi");

        driver.findElement(By.id("regEmail"))
              .sendKeys("janavi@gmail.com");

        driver.findElement(By.id("regPassword"))
              .sendKeys("123456");

        driver.findElement(
            By.cssSelector("#registerSection button[type='submit']")
        ).click();

        driver.switchTo().alert().accept();

        // Now login with the registered account
        driver.findElement(By.id("loginBtn")).click();

        driver.findElement(By.id("loginEmail"))
              .sendKeys("janavi@gmail.com");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("123456");

        driver.findElement(
            By.cssSelector("#loginSection button[type='submit']")
        ).click();

        String message = driver.switchTo().alert().getText();

        Assert.assertTrue(
            message.contains("Welcome"),
            "Login unsuccessful"
        );

        driver.switchTo().alert().accept();

        System.out.println("Login successful");
    }

    @Test(priority = 3)
    public void invalidLogin() {

        driver.findElement(By.id("loginBtn")).click();

        driver.findElement(By.id("loginEmail"))
              .sendKeys("wrong@gmail.com");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("wrong123");

        driver.findElement(
            By.cssSelector("#loginSection button[type='submit']")
        ).click();

        String message = driver.switchTo().alert().getText();

        // Verify that the website displays the correct error
        Assert.assertEquals(
            message,
            "Invalid Email or Password!"
        );

        driver.switchTo().alert().accept();

        // Intentionally fail this test with the requested message
        Assert.fail("invalid login");
    }
}
