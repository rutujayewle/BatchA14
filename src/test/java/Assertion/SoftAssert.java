package Assertion;

import static org.testng.AssertJUnit.assertNull;

import java.time.Duration;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.AssertJUnit.assertNotNull;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;



public class SoftAssert {
public static WebDriver driver=null;
@Test
public void main() throws InterruptedException {
SoftAssert soft=new SoftAssert();
soft.assertNull(driver,"it doesnt contain null");
System.out.println("it contain null");
String expected_url="https://demowebshop.tricentis.com/";// when we remove (/) slash it gives the error called as Assertion Error.
driver=new ChromeDriver();
soft.assertNotNull(driver,"contains null");
System.out.println();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://demowebshop.tricentis.com/");
Thread.sleep(1000);
String actual_url=driver.getCurrentUrl();
soft .assertEquals(actual_url,expected_url);
//soft.assertNotEquals(actual_url,expected_url);
System.out.println("i am in DWS");
/// this is a assert TRUE OR FALSE METHOD
WebElement excellent = driver.findElement(By.id("pollanswers-1"));
excellent.click();
soft.assertTrue(excellent.isSelected(),"Excellent radio button is not selected");
//soft.assertFalse(excellent.isSelected(),"Excellent radio button is selected");
System.out.println("Excellent radio button is not selected");
soft.assertAll();
}
private void assertEquals(String actual_url, String expected_url) {
	// TODO Auto-generated method stub
	
}
private void assertNotNull(WebDriver driver2, String string) {
	// TODO Auto-generated method stub
	
}
private void assertNull(WebDriver driver2, String string) {
	// TODO Auto-generated method stub
	
}
private void assertAll() {
	// TODO Auto-generated method stub
	
}
private void assertTrue(boolean selected, String string) {
	// TODO Auto-generated method stub
	
}

	
}

