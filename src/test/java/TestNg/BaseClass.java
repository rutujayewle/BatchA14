package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass
{

	static WebDriver driver;

	public void precondition() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
	}

	public void login()
	{
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("aarticsathe@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("Aaru04");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}

	public void logOut()
	{
		driver.findElement(By.linkText("Log out")).click();
	}

	public void postCondition()
	{
		driver.close();
	}
}