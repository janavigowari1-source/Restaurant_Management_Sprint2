
package com.Restaurant.RestaurantTests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FoodMenuTest extends BaseRestaurantTest {

    @Test(priority = 1)
    public void verifyFoodCards() {

        List<WebElement> food = driver.findElements(
                By.className("food-card"));

        System.out.println("Total food items: " + food.size());

        Assert.assertTrue(food.size() > 0,
                "No food items displayed");
    }

    @Test(priority = 2)
    public void verifyFoodInformation() {

        List<WebElement> foodNames = driver.findElements(
                By.cssSelector(".food-card h3"));

        for (WebElement item : foodNames) {

            System.out.println("Food Name: " + item.getText());
        }

        Assert.assertTrue(foodNames.size() > 0,
                "Food names not displayed");
    }

    @Test(priority = 3)
    public void verifyFoodPrices() {

        List<WebElement> prices = driver.findElements(
                By.cssSelector(".food-card p"));

        Assert.assertEquals(prices.size(), 6);

        System.out.println("Food prices verified");
    }

    @Test(priority = 4)
    public void verifyAddToCartButtons() {

        List<WebElement> buttons = driver.findElements(
                By.xpath("//div[@class='food-card']//button"));

        Assert.assertTrue(buttons.size() > 0,
                "Add to Cart buttons not found");

        System.out.println("Add to Cart buttons verified");
    }
}
