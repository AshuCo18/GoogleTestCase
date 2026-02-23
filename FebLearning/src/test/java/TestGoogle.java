import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TestGoogle {

	public static void main(String args[])
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		driver.manage().window().maximize();
		
        String GetTitle = driver.getTitle();
		
		String ExpectedTitle = "Google";
		
		Assert.assertEquals(GetTitle,ExpectedTitle,"Title does not match" );
		
		WebElement SearchBox =driver.findElement(By.xpath("//textarea[@jsname='yZiJbe']"));
		
		SearchBox.sendKeys("iphone");
		
		SearchBox.submit();
		
		
		
		
	}
	
	
}
