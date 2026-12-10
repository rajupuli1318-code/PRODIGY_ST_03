
package com.prodigy.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void validLoginTest() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pause();
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pause();
        driver.findElement(By.id("login-button")).click();
        pause();

        wait.until(ExpectedConditions.urlContains("inventory"));

        WebElement heading = driver.findElement(By.className("title"));
        Assert.assertEquals(heading.getText(), "Products");
        pause();
    }

    @Test
    public void invalidUsernameTest() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        pause();
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pause();
        driver.findElement(By.id("login-button")).click();
        pause();

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")));

        Assert.assertTrue(errorMessage.isDisplayed());
    }

    @Test
    public void invalidPasswordTest() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pause();
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        pause();
        driver.findElement(By.id("login-button")).click();
        pause();

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")));
        pause();

        Assert.assertTrue(errorMessage.isDisplayed());
    }

    @Test
    public void emptyLoginTest() {
        driver.findElement(By.id("login-button")).click();
        pause();

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")));
        pause();

        Assert.assertTrue(errorMessage.isDisplayed());
    }

    @Test
    public void emptyUsernameTest() {
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        pause();
        driver.findElement(By.id("login-button")).click();
        pause();

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")));
        pause();

        Assert.assertTrue(errorMessage.isDisplayed());
    }

    @Test
    public void emptyPasswordTest() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        pause();
        driver.findElement(By.id("login-button")).click();
        pause();

        WebElement errorMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")));
        pause();

        Assert.assertTrue(errorMessage.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    public void pause() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
