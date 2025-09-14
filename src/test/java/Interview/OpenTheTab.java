package Interview;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenTheTab {
	public static void main(String [] args) {

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	
//	String url = driver.getCurrentUrl();
//	System.out.println(url);
//	 String title = driver.getTitle();
//	 System.out.print(title);
	driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
    
	driver.findElement(By.xpath("//span[normalize-space()='Wish List (0)']")).click();
	driver.findElement(By.xpath("//span[normalize-space()='Shopping Cart']")).click();
	driver.findElement(By.xpath("//span[normalize-space()='Checkout']")).click();
	driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
	driver.findElement(By.linkText("Register")).click();
	driver.findElement(By.id("input-firstname")).sendKeys("Amol");
	driver.findElement(By.id("input-lastname")).sendKeys("chimadahge");
	driver.findElement(By.id("input-email")).sendKeys("Amol@1234.com");
    driver.findElement(By.id("input-telephone")).sendKeys("7878789878");
    driver.findElement(By.name("newsletter")).click();
    driver.findElement(By.xpath("//input[@name='agree']")).click();
    driver.findElement(By.xpath("//input[@value='Continue']"));
    
    driver.findElement(By.linkText("Qafox.com")).click();
	driver.findElement(By.name("search")).sendKeys("Mac");
    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
    driver.findElement(By.linkText("Desktops")).click();
    driver.findElement(By.linkText("PC (0)")).click();
    driver.findElement(By.linkText("Mac (1)")).click();
    driver.findElement(By.linkText("Show All Desktops")).click();

    driver.findElement(By.linkText("Laptops & Notebooks")).click();
    driver.findElement(By.linkText("Macs (0)")).click();
    driver.findElement(By.linkText("Windows (0)")).click();
    driver.findElement(By.linkText("Show All Laptops & Notebooks")).click();

    driver.findElement(By.linkText("Components")).click();
    driver.findElement(By.linkText("Mice and Trackballs (0)")).click();
    driver.findElement(By.linkText("Printers (0)")).click();
    driver.findElement(By.linkText("Scanners (0)")).click();
    driver.findElement(By.linkText("Web Cameras (0)")).click();
    driver.findElement(By.linkText("Show All Components")).click();

    
   driver.navigate().back();
   driver.navigate().back();
   driver.navigate().back();
   driver.navigate().back();
//   driver.navigate().refresh();
   driver.navigate().forward();
   driver.navigate().forward(); 
   driver.navigate().forward();
   driver.navigate().forward();
    
     // Close the browser window
     driver.close();
	
	}
	
}
