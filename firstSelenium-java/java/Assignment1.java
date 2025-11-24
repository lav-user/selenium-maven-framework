import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment1 {
	public static void main(String args[]) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='option1']")).isSelected());
		
		driver.findElement(By.xpath("//input[@value='option1']")).click();
		
		
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='option1']")).isSelected());
		
		driver.findElement(By.xpath("//input[@value='option1']")).click();
		
		
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='option1']")).isSelected());
				
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		
		//input[@type='checkbox']
	}

}
