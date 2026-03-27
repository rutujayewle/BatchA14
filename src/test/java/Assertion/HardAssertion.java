package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssertion {
	@Test
	public void main() throws InterruptedException {
		
		WebDriver driver = null;
		assertNull(driver,"it doesnt contain null");
		System.out.println("it contains null");
		String expected_url="https://demowebshop.tricentis.com/";// when we remove (/) slash it gives the error called as Assertion Error.
		 driver=new ChromeDriver();
		 assertNotNull(driver,"contains null");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String actual_url=driver.getCurrentUrl();
		// Using assertEqual method if it is same then condition is satisfied.
		assertEquals(actual_url,expected_url);
		//Using assertNotEqual: if it is not same then condition is satisfied.
		assertNotEquals(actual_url,expected_url);
		System.out.println("i am in DWS");
		/// this is a assert TRUE OR FALSE METHOD
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		//assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
		assertFalse(excellent.isSelected(),"Excellent radio button is selected");
		System.out.println("Excellent radio button is not selected");
	}

}
