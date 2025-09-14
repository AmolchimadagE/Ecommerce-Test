package Interview;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleWindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		System.out.print(driver.getTitle());
		
		// First Window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.facebook.com");
//		System.out.print(driver.getTitle());
		Thread.sleep(3000);
		
		//First window
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.youtube.com");
//		System.out.print(driver.getTitle());
		Thread.sleep(5000);
		
		
		List <String> window = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(window.get(1));
		System.out.println(driver.getTitle());
		
		driver.findElement(null);
		
		
		

	
	    
		
		
		// 
		}

}
