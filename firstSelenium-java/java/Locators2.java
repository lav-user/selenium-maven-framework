import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.*;

public class Locators2 {

	
	
public static void main(String args[]) throws InterruptedException {
	
	String name="Lavanya";
	
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	String password=getPassword(driver);
	
	System.out.println("The password grabbed is :" + password);

	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	
	driver.findElement(By.id("inputUsername")).sendKeys(name);
	driver.findElement(By.name("inputPassword")).sendKeys(password);

	driver.findElement(By.className("signInBtn")).click();

	System.out.println("Validating the web page content");
	
	Thread.sleep(1000);
	System.out.println(driver.findElement(By.tagName("p")).getText());
	
	Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
	
	Assert.assertEquals(driver.findElement(By.cssSelector("div[class=\"login-container\"] h2")).getText(), "Hello " + name +",");
//	Thread.sleep(2000);
	
	//Xpath - text()
//	driver.findElement(By.xpath("//button[text()='Log Out']")).click();
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Log Out']"))).click();
	
	
	driver.close();
	
}


public static String getPassword(WebDriver driver) throws InterruptedException {
	
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	
	driver.findElement(By.linkText("Forgot your password?")).click();
	
	Thread.sleep(1000);
	
	driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
	
	String passwordText = driver.findElement(By.cssSelector("form p")).getText();
	
	System.out.println(passwordText);
	String[] passwordArray= passwordText.split("'");
	String password = passwordArray[1].split("'")[0];
	
	System.out.println(password);
	
	return password;
	
	
}


}

