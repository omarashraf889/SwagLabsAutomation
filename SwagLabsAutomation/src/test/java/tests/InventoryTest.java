package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DataDriven;

public class InventoryTest extends BaseTest {
    public class inventoryTest {

        WebDriver driver;

        @BeforeMethod
        public void setup() {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");


            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();
        }

        @Test
        public void PageElements() {


            Assert.assertEquals(driver.getTitle(), "Swag Labs");
            Assert.assertTrue(driver.findElement(By.className("shopping_cart_link")).isDisplayed()
            );


            int productsCount = driver.findElements(By.className("inventory_item")).size();

            Assert.assertEquals(productsCount, 6);
        }

        @AfterMethod
        public void tearDown() {
            driver.quit();
        }
    }
}