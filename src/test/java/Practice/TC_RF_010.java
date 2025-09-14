package Practice;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_RF_010 {

    @Test
    public void verifyRegisteringAccountUsingInvalidEmails() throws InterruptedException, IOException {
        // Invalid emails to test
        String[] invalidEmails = {
            "amotoori", 
            "amotoori@", 
            "amotoori@gmail", 
            "amotoori@gmail."
        };

        for (int i = 0; i < invalidEmails.length; i++) {

            WebDriver driver = new ChromeDriver();  // Open browser
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
            driver.get("https://tutorialsninja.com/demo");

            // Navigate to register page
            driver.findElement(By.xpath("//span[text()='My Account']")).click();
            driver.findElement(By.linkText("Register")).click();

            // Fill form with test data
            driver.findElement(By.id("input-firstname")).sendKeys("Arun");
            driver.findElement(By.id("input-lastname")).sendKeys("Motoori");
            driver.findElement(By.id("input-email")).sendKeys(invalidEmails[i]);  // Use current invalid email
            driver.findElement(By.id("input-telephone")).sendKeys("1234567890");
            driver.findElement(By.id("input-password")).sendKeys("12345");
            driver.findElement(By.id("input-confirm")).sendKeys("12345");

            driver.findElement(By.xpath("//input[@name='newsletter'][@value='1']")).click();  // Subscribe
            driver.findElement(By.name("agree")).click();  // Agree terms
            driver.findElement(By.xpath("//input[@value='Continue']")).click();  // Submit

            Thread.sleep(3000);  // Wait

            // Take screenshot for each test case
            File srcScreenshot = driver.findElement(By.xpath("//form[@class='form-horizontal']"))
                                       .getScreenshotAs(OutputType.FILE);
            FileHandler.copy(
                srcScreenshot, 
                new File(System.getProperty("user.dir") + "\\Screenshots\\InvalidEmail_" + (i+1) + ".png")
            );

            driver.quit();  // Close browser
        }
    }
}
