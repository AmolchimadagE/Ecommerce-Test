package Practice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterNavigationTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://tutorialsninja.com/demo/");
    }

    @Test(priority = 1)
    public void testNavigationFromMyAccountMenu() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();

        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Register Account"), "Failed to navigate from My Account > Register");
    }

    @Test(priority = 2)
    public void testNavigationFromLoginPageNewCustomerBox() {
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
        driver.findElement(By.xpath("//a[text()='Continue']")).click(); // 'Continue' under New Customer

        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Register Account"), "Failed to navigate from Login page > Continue");
    }

    @Test(priority = 3)
    public void testNavigationFromRightColumn() {
        // This assumes you're already on Home Page
        WebElement registerRightColumn = driver.findElement(By.xpath("//a[text()='Register']"));
        registerRightColumn.click();

        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Register Account"), "Failed to navigate from right column Register link");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
