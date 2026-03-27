package DDA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class Parameterization {
	public static WebDriver driver;
	@Parameters({"browser","url","username","password"})
	@Test
	public void main1(String browser,String url,String username,String password)throws InterruptedException {
		if(browser.equalsIgnoreCase(browser)) {
			driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("yewlerutuja@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("Rutuja@123");
		//driver.findElement(By.cssSelector())
	}

}
