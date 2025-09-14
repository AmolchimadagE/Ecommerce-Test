package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class TC_RF_007 {

    @Test
    public void verifyNavigatingToRegisterAccountUsingMultipleWays() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://tutorialsninja.com/demo/");

        // ====== Method 1: From "My Account" > Register ======
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']/li/a[text()='Register']")).isDisplayed(),
                "Register page not displayed via My Account > Register");

        // Go back to home
//        driver.navigate().back();
//        driver.navigate().back();

        // ====== Method 2: From Login > New Customer > Continue ======
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        driver.findElement(By.xpath("//a[@class='btn btn-primary']")).click();  // Continue under New Customer
        Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']/li/a[text()='Register']")).isDisplayed(),
                "Register page not displayed via Login > Continue");

        // Go back to home
        driver.navigate().to("https://tutorialsninja.com/demo/");

        // ====== Method 3: From Right Column link ======
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        driver.findElement(By.xpath("//a[@class='list-group-item'][text()='Register']")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']/li/a[text()='Register']")).isDisplayed(),
                "Register page not displayed via Right Column Register");

        // Close the browser
//        driver.quit();
    }
}
