package com.example.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    public void testExpressenNavigation() {

        driver.get("https://www.expressen.se/");

        WebElement nyheter = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Nyheter"))
        );
        nyheter.click();

        WebElement sverige = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Sverige"))
        );
        sverige.click();

        WebElement firstArticle = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("main a h2"))
        );
        firstArticle.click();

        assertFalse(driver.getTitle().isEmpty());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}