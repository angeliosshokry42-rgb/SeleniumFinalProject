package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://practice.expandtesting.com/login");
    }

    // TEST 1: Valid Login
    @Test
    public void validLoginTest() {

        driver.findElement(By.name("username"))
              .sendKeys("practice");

        driver.findElement(By.name("password"))
              .sendKeys("SuperSecretPassword!");

        // Submit the login form
        driver.findElement(By.name("password")).submit();

        // Wait until secure page opens
        wait.until(ExpectedConditions.urlContains("/secure"));

        assertTrue(
            driver.getCurrentUrl().contains("/secure"),
            "Valid login failed"
        );
    }

    // TEST 2: Invalid Username
    @Test
    public void invalidUsernameTest() {

        driver.findElement(By.name("username"))
              .sendKeys("wrongUser123");

        driver.findElement(By.name("password"))
              .sendKeys("SuperSecretPassword!");

        // Submit the login form
        driver.findElement(By.name("password")).submit();

        // Wait for error message
        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("flash")
            )
        );

        System.out.println("Invalid Username Message: " + message.getText());

        assertTrue(
            message.getText().toLowerCase().contains("invalid"),
            "Invalid username should show an error message"
        );

        assertFalse(
            driver.getCurrentUrl().contains("/secure"),
            "Invalid username should not access secure page"
        );
    }

    // TEST 3: Invalid Password
    @Test
    public void invalidPasswordTest() {

        driver.findElement(By.name("username"))
              .sendKeys("practice");

        driver.findElement(By.name("password"))
              .sendKeys("WrongPassword");

        // Submit the login form
        driver.findElement(By.name("password")).submit();

        // Wait for error message
        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("flash")
            )
        );

        System.out.println("Invalid Password Message: " + message.getText());

        assertTrue(
            message.getText().toLowerCase().contains("invalid"),
            "Invalid password should show an error message"
        );

        assertFalse(
            driver.getCurrentUrl().contains("/secure"),
            "Invalid password should not access secure page"
        );
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}