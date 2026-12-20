


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Restaurant.RestaurantTests.BaseRestaurantTest;

public class RestaurantHomePageTest extends BaseRestaurantTest {

    @Test(priority = 1)
    public void verifyTitle() {

        String title = driver.getTitle();

        System.out.println("Page title: " + title);

        Assert.assertTrue(title.contains("FoodieHub"),
                "Incorrect page title");
    }

    @Test(priority = 2)
    public void verifyURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("restaurant.html"),
                "Incorrect website URL");

        System.out.println("URL verified");
    }

    @Test(priority = 3)
    public void verifyHomeSection() {

        boolean result = driver.findElement(
                By.id("homeSection")).isDisplayed();

        Assert.assertTrue(result, "Home section is not displayed");

        System.out.println("Home section verified");
    }

    @Test(priority = 4)
    public void verifyFoodMenu() {

        int foodCount = driver.findElements(
                By.className("food-card")).size();

        System.out.println("Total food items: " + foodCount);

        Assert.assertEquals(foodCount, 6);

        System.out.println("Food menu verified");
    }

    // Intentionally failed test case
    @Test(priority = 5)
    public void verifyIncorrectTitle() {

        String title = driver.getTitle();

        Assert.assertEquals(title, "Hotel Management System");
    }
}
