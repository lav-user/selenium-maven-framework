import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class dropDown {
	
	
	//a[@value='MAA']
	
	public static void main(String args[]) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/#");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXTaction")).click();
		
		driver.findElement(By.xpath("//a[@value='MAA']")).click();
		
		Thread.sleep(1000);
		
		//using Index
		
		//driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click();
		
		//div[@class='right1']//a[@value='BLR']
		//If index is not acceptable by team lead
		
		//parent child relation xpath
		
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR']//a[@value='BLR']")).click();
		
		driver.findElement(By.cssSelector("a[class='ui-state-default ui-state-active']")).click();
		
	}

}
