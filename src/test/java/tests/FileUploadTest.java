package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

public class FileUploadTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        driver.get(
            "https://practice.expandtesting.com/upload"
        );
    }

    // Get File Path
    public String getFilePath() {

        Path filePath = Paths.get(
            System.getProperty("user.dir"),
            "upload-test.txt"
        ).toAbsolutePath();

        assertTrue(
            Files.exists(filePath),
            "Upload file does not exist: " + filePath
        );

        return filePath.toString();
    }

    // TC04 - Valid File Upload
    @Test
    public void validFileUploadTest() {

        String filePath = getFilePath();

        WebElement fileInput = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.id("fileInput")
            )
        );

        fileInput.sendKeys(filePath);

        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("fileSubmit")
            )
        );

        submitButton.click();

        WebElement body = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.tagName("body")
            )
        );

        wait.until(
            ExpectedConditions.textToBePresentInElement(
                body, "upload-test.txt"
            )
        );

        assertTrue(
            body.getText().contains("upload-test.txt"),
            "Uploaded file name was not found"
        );
    }

    // TC05 - Upload Without File
    @Test
    public void uploadWithoutFileTest() {

        WebElement fileInput = driver.findElement(
            By.id("fileInput")
        );

        assertTrue(
            fileInput.getAttribute("required") != null,
            "File input should be required"
        );

        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("fileSubmit")
            )
        );

        submitButton.click();

        assertTrue(
            driver.getCurrentUrl().contains("/upload"),
            "Form should not submit without a file"
        );

        assertTrue(
            fileInput.getAttribute("value").isEmpty(),
            "No file should be selected"
        );
    }

    // TC06 - Verify Selected File Name
    @Test
    public void verifyFileNameTest() {

        String filePath = getFilePath();

        WebElement fileInput = driver.findElement(
            By.id("fileInput")
        );

        fileInput.sendKeys(filePath);

        String selectedFile = fileInput.getAttribute("value");

        assertTrue(
            selectedFile.contains("upload-test.txt"),
            "Selected file name is incorrect"
        );
    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}