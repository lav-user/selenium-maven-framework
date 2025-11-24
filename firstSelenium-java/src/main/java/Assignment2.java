import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {
	
	public static void main(String args[]) {
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		
		driver.findElement(By.name("name")).sendKeys("Lavanya");
		driver.findElement(By.name("email")).sendKeys("dummy@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("password");
		driver.findElement(By.xpath("(//input[contains(@class, 'form-check-input')])[1]")).click();
		
		WebElement staticdropdown=driver.findElement(By.id("exampleFormControlSelect1"));
		
		Select dropdown = new Select(staticdropdown);
		
		dropdown.selectByIndex(2);
		
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
	}

}
