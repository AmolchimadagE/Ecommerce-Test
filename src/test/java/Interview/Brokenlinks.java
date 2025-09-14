package Interview;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Brokenlinks {
public static void main(String []args) throws MalformedURLException, IOException {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.get("http://automationexercise.com");
	driver.manage().window().maximize();
    List <WebElement> links = driver.findElements(By.tagName("a"));
//   System.out.println("The linkssize" + links.getSize());
   
    for (WebElement link : links) {
        String url = link.getAttribute("href");

        if (url == null || url.isEmpty()) {
            System.out.println("URL is empty");
            continue;
        }

        try {
            HttpURLConnection connection = (HttpURLConnection) (new URL(url).openConnection());
            connection.setRequestMethod("HEAD");
            connection.connect();

            int responseCode = connection.getResponseCode();  // ✅ declare here

            if (responseCode >= 400) {
                System.out.println(url + " is BROKEN (Code: " + responseCode + ")");
            } else {
                System.out.println(url + " is OK (Code: " + responseCode + ")");
            }

        } catch (Exception e) {
            System.out.println("Error with URL: " + url + " -> " + e.getMessage());
        }
    }

	}

  

   
    
}
