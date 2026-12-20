
package com.Restaurant.RestaurantTests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RestaurantEndToEndTest extends BaseRestaurantTest {

    WebDriverWait wait;

    @BeforeMethod
    public void prepareTest() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Check whether user is already logged in
        boolean loggedIn = driver.findElement(
            By.id("logoutBtn")
        ).isDisplayed();

        // Login if user is not logged in
        if (!loggedIn) {

            driver.findElement(By.id("loginBtn")).click();

            driver.findElement(By.id("loginEmail"))
                  .clear();

            driver.findElement(By.id("loginEmail"))
                  .sendKeys("janavi@gmail.com");

            driver.findElement(By.id("loginPassword"))
                  .clear();

            driver.findElement(By.id("loginPassword"))
                  .sendKeys("123456");

            driver.findElement(
                By.xpath("//button[text()='Login']")
            ).click();

            Alert loginAlert = wait.until(
                ExpectedConditions.alertIsPresent()
            );

            System.out.println(
                "Login Message: " + loginAlert.getText()
            );

            loginAlert.accept();

            Assert.assertTrue(
                driver.findElement(By.id("logoutBtn")).isDisplayed(),
                "Login unsuccessful!"
            );

            System.out.println("Login successful!");

        } else {

            System.out.println("User is already logged in!");

        }

        // Open Cart
        driver.findElement(
            By.xpath("//button[contains(text(),'Cart')]")
        ).click();

        // Check whether Clear Cart button exists
        if (driver.findElements(
                By.xpath("//button[contains(normalize-space(),'Clear Cart')]")
            ).size() > 0) {

            driver.findElement(
                By.xpath("//button[contains(normalize-space(),'Clear Cart')]")
            ).click();

            Alert clearAlert = wait.until(
                ExpectedConditions.alertIsPresent()
            );

            clearAlert.accept();

            System.out.println("Previous cart items cleared");

        } else {

            System.out.println("Cart is already empty");

        }

        // Return to Home
        driver.findElement(
            By.xpath("//button[normalize-space()='Home']")
        ).click();

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("homeSection")
            )
        );

        System.out.println("Home page is ready");

    }


    // Test Case 1: Add Single Food to Cart

    @Test(priority = 1)
    public void verifyAddSingleFoodToCart() {

        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Pizza')]")
        ).click();

        Alert alert = wait.until(
            ExpectedConditions.alertIsPresent()
        );

        String message = alert.getText();

        System.out.println("Add to Cart Message: " + message);

        alert.accept();

        driver.findElement(
            By.xpath("//button[contains(text(),'Cart')]")
        ).click();

        String cartText = driver.findElement(
            By.id("cartItems")
        ).getText();

        Assert.assertTrue(
            cartText.contains("Cheese Pizza"),
            "Cheese Pizza was not added to cart"
        );

        System.out.println("Cheese Pizza added successfully");

    }


    // Test Case 2: Add Multiple Food Items

    @Test(priority = 2)
    public void verifyAddMultipleFoodToCart() {

        // Add Cheese Pizza
        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Pizza')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        // Add Cheese Burger
        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Burger')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        // Add Veg Biryani
        driver.findElement(
            By.xpath("//button[contains(@onclick,'Veg Biryani')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        // Open Cart
        driver.findElement(
            By.xpath("//button[contains(text(),'Cart')]")
        ).click();

        String cartText = driver.findElement(
            By.id("cartItems")
        ).getText();

        Assert.assertTrue(cartText.contains("Cheese Pizza"));
        Assert.assertTrue(cartText.contains("Cheese Burger"));
        Assert.assertTrue(cartText.contains("Veg Biryani"));

        System.out.println("Multiple food items added successfully");

    }


    // Test Case 3: Verify Cart Total

    @Test(priority = 3)
    public void verifyCartTotal() {

        // Add Cheese Pizza
        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Pizza')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        // Add Cheese Burger
        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Burger')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        // Open Cart
        driver.findElement(
            By.xpath("//button[contains(text(),'Cart')]")
        ).click();

        String total = driver.findElement(
            By.id("total")
        ).getText();

        System.out.println("Cart Total: " + total);

        Assert.assertTrue(
            total.contains("400"),
            "Incorrect cart total"
        );

        System.out.println("Cart total verified successfully");

    }


    // Test Case 4: Remove Food from Cart (Intentionally Failed)

    @Test(priority = 4)
    public void verifyRemoveFoodFromCart() {

        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Pizza')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        driver.findElement(
            By.xpath("//button[contains(text(),'Cart')]")
        ).click();

        driver.findElement(
            By.xpath("//button[text()='Remove']")
        ).click();

        String cartText = driver.findElement(
            By.id("cartItems")
        ).getText();

        // Intentionally incorrect assertion
        Assert.assertTrue(
            cartText.contains("Food is still available"),
            "Incorrect remove cart result"
        );

    }


    // Test Case 5: Clear Cart (Intentionally Failed)

    @Test(priority = 5)
    public void verifyClearCart() {

        driver.findElement(
            By.xpath("//button[contains(@onclick,'Cheese Pizza')]")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        driver.findElement(
            By.xpath("//button[contains(text(),'Cart')]")
        ).click();

        driver.findElement(
            By.xpath("//button[text()='Clear Cart']")
        ).click();

        wait.until(ExpectedConditions.alertIsPresent()).accept();

        String cartText = driver.findElement(
            By.id("cartItems")
        ).getText();

        // Intentionally incorrect assertion
        Assert.assertTrue(
            cartText.contains("Cart is not empty"),
            "Incorrect clear cart result"
        );

    }

}
