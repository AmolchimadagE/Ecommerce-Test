package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class TC_RF_008 {

    @Test
    public void verifyMismatchedPasswordsDuringRegistration() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://tutorialsninja.com/demo/");

        // Navigate to Register page
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();

        // Fill required fields with dummy data
        driver.findElement(By.id("input-firstname")).sendKeys("John");
        driver.findElement(By.id("input-lastname")).sendKeys("Doe");
        driver.findElement(By.id("input-email")).sendKeys("john" + System.currentTimeMillis() + "@example.com");
        driver.findElement(By.id("input-telephone")).sendKeys("9876543210");

        // Password and Confirm password mismatch
        driver.findElement(By.id("input-password")).sendKeys("12345");
        driver.findElement(By.id("input-confirm")).sendKeys("abcde");

        // Newsletter - No (default), Agree to Privacy Policy
        driver.findElement(By.name("agree")).click();

        // Click on Continue
        driver.findElement(By.xpath("//input[@value='Continue']")).click();
        Thread.sleep(5000);

        // Verify error message
        boolean isErrorDisplayed = driver.getPageSource().contains("Password confirmation does not match password!");
        Assert.assertTrue(isErrorDisplayed, "Expected warning not displayed for mismatched passwords.");

        driver.quit();
    }
}
