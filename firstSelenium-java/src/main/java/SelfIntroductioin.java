import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelfIntroductioin {
	
	public static void main(String[] args) {
		
		//invoking browser
		//chrome -> chromedriver -> Methods
		
		//ChromeDriver driver = new ChromeDriver();
		//FirefoxDriver driver1 = new FirefoxDriver();
		
		//web driver is a interface  
		
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\cools\\Downloads\\Lavanya_World\\chromedriver-win64");
		//WebDriver driver = new ChromeDriver();
		
		System.setProperty("webdriver.gecko.driver", "C:\\Users\\cools\\Downloads\\Lavanya_World\\geckodriver-win64");
		//WebDriver driver=new FirefoxDriver();
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\cools\\Downloads\\Lavanya_World\\drivers\\edgedriver_win64");
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://rahulshettyacademy.com/");
		String title= driver.getTitle();
		System.out.println(title+ " is the title");
		String getURL= driver.getCurrentUrl();
		System.out.println(getURL);
		driver.close();
		
		
		
	}
}
