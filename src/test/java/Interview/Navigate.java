package Interview;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        // Navigate to first site
        driver.get("https://www.google.com");
        System.out.println("Opened Google");

        // Navigate to another site
        driver.navigate().to("https://www.selenium.dev");
        System.out.println("Navigated to Selenium");

        // Go back to Google
        driver.navigate().back();
        System.out.println("Back to Google");

        // Go forward to Selenium
        driver.navigate().forward();
        System.out.println("Forward to Selenium");

        // Refresh the page
        driver.navigate().refresh();
        System.out.println("Page refreshed");

        driver.quit();
    }
}
