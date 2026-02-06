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
import pages.LoginPage;
import utils.DataDriven;

public class LoginTest extends BaseTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void validLoginTest() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html")
        );
    }

    @Test
    public void invalidLoginTest() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");

        driver.findElement(By.id("password")).sendKeys("wrong_pass");

        driver.findElement(By.id("login-button")).click();

        String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        Assert.assertTrue(errorMsg.contains("Username and password do not match")
        );
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
