package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCaseOne {

    WebDriver driver;

    // Open Browser
    @BeforeClass
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
    }

    // Login
    @BeforeMethod
    public void login() {
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("test123");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    // Test Case
    @Test
    public void giftCardTest() throws InterruptedException {

        // Verify page using URL
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("demowebshop"));

        // Scroll down
        Thread.sleep(2000);

        // Click $25 Gift Card
        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

        // Fill gift card details
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Rutuja");
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("test@gmail.com");
        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Rutuja");
        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("rutuja@gmail.com");

        // Change quantity to 2
        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

        // Add to cart
        driver.findElement(By.id("add-to-cart-button-2")).click();

        // Verify product added
        String message = driver.findElement(By.xpath("//p[@class='content']")).getText();
        Assert.assertTrue(message.contains("added"));
    }

    // Logout
    @AfterMethod
    public void logout() {
        driver.findElement(By.linkText("Log out")).click();
    }

    // Close Browser
    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}