package Practice;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_011 {

    @Test
    public void verifyRegisterAccountByProvidingInvalidTelephoneNumber() {
        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://tutorialsninja.com/demo/");

        // Navigate to Register Page
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();

        // Fill registration form with invalid telephone number
        driver.findElement(By.id("input-firstname")).sendKeys("Arun");
        driver.findElement(By.id("input-lastname")).sendKeys("Motoori");
        driver.findElement(By.id("input-email")).sendKeys(generateBrandNewEmail());
        driver.findElement(By.id("input-telephone")).sendKeys("abcde"); // Invalid
        driver.findElement(By.id("input-password")).sendKeys("12345");
        driver.findElement(By.id("input-confirm")).sendKeys("12345");
        driver.findElement(By.xpath("//input[@name='newsletter'][@value='1']")).click(); // Subscribe
        driver.findElement(By.name("agree")).click(); // Agree to terms
        driver.findElement(By.xpath("//input[@value='Continue']")).click(); // Submit form

        // Validate the warning message
        WebElement telephoneWarning = driver.findElement(By.xpath("//div[contains(@class, 'text-danger') and contains(text(),'Telephone')]"));
        String actualWarningMessage = telephoneWarning.getText();
        String expectedWarningMessage = "Telephone must be between 3 and 32 characters!";

        Assert.assertEquals(actualWarningMessage, expectedWarningMessage, "Warning message does not match!");

        // Close the browser
        driver.quit();
    }

    public String generateBrandNewEmail() {
        return "user" + new Date().getTime() + "@test.com";
    }
}
