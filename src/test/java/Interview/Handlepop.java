package Interview;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Handlepop {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://chat.openai.com/");
		System.out.print("The title is" + driver.getTitle());// first window
		Thread.sleep(3000);
		
		driver.switchTo().newWindow(WindowType.TAB);//second tab
		driver.get("https://www.google.com/");
		System.out.print(driver.getTitle());
		Thread.sleep(3000);
		
		driver.switchTo().newWindow(WindowType.TAB); // Third tab
		driver.get("https://tutorialsninja.com/demo/");
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		
	     List <String> tab = new ArrayList<> (driver.getWindowHandles());
//	     driver.switchTo().window(tab.get(1));
//	     System.out.print(driver.getTitle());
	     
//	     driver.findElement(By.id("prompt-textarea")).sendKeys("full from LED");
	      driver.switchTo().window(tab.get(2));
	      
	     
	     
	     
	  

	     

	
//		
//	    Alert alert = driver.switchTo().alert();
//	    System.out.println("Accept the alert"+ alert.getText());
//	    
	    
	    
	    
	    
	}

}
