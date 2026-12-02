package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d= new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().window().maximize();
		WebDriverWait w=new WebDriverWait(d, Duration.ofMinutes(2));
	
		/** 
		 Waits are of 3 types
		 1. Implicit wait
		 2. Explicit wait - Thread.sleep();
		 3. Fluent wait
		 **/
		
		WebElement username=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		username.sendKeys("Admin");
		
		WebElement password=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@type,'password')]")));
		password.sendKeys("admin123");
		
		WebElement login=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit'][contains(.,'Login')]")));
		login.click();
		
		WebElement pim=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='oxd-main-menu-item'][contains(.,'PIM')]")));
		pim.click();
		
		WebElement add=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='button'][contains(.,'Add')]")));
		add.click();
		
		WebElement ename=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
		ename.sendKeys("Nikil");
		
		WebElement mname=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='middleName']")));
		mname.sendKeys("Edwin");
		
		
		WebElement lname=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='lastName']")));
		lname.sendKeys("Varghese");
		
		
		WebElement save=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Save')]")));
		save.click();
		
		pim.click();
	}

}
