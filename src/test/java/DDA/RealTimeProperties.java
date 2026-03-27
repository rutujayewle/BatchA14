//package DDA;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.annotations.Test;
//
//public class RealTimeProperties {
//public static WebDriver driver;
//@Test
//public void login() throws IOException, InterruptedException  {
//	Properties prop=new Properties();
//	FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
//	prop.load(fis);
//	String Browser = prop.getProperty("browser");
//	String url= prop.getProperty("url");
//	String username= prop.getProperty("username");
//	String password = prop.getProperty("password");
//	if(Browser.equalsIgnoreCase("chrome")) {
//		driver=new ChromeDriver();
//		
//	}
//	else if(Browser.equalsIgnoreCase("edge")) {
//		driver=new EdgeDriver();
//		
//		
//	}
//	else if(Browser.equalsIgnoreCase("firefox")) {
//		driver=new firefoxDriver();
//	}
//	else {
//		driver=new ChromeDriver();
//	}
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	Thread.sleep(1000);
//	driver.get(url);
//	driver.findElement(By.className("ico-login")).click();
//	driver.findElement(By.id("Email")).sendKeys(username);
//	driver.findElement(By.name("Password")).sendKeys(password);
//	driver.findElement(By.cssSelector(".button-1.login-button")).click();
//	Thread.sleep(3000);
//	driver.close();
//}
//}
//package DDA;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.annotations.Test;
//
//public class RealTimeProperties {
//
//    public static WebDriver driver;
//
//    @Test
//    public void login() throws IOException, InterruptedException {
//
//        Properties prop = new Properties();
//        FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
//        prop.load(fis);
//
//        String Browser = prop.getProperty("browser");
//        String url = prop.getProperty("url");
//        String username = prop.getProperty("username");
//        String password = prop.getProperty("password");
//
//        if (Browser.equalsIgnoreCase("chrome")) {
//            driver = new ChromeDriver();
//        } 
//        else if (Browser.equalsIgnoreCase("edge")) {
//            driver = new EdgeDriver();
//        } 
//        else if (Browser.equalsIgnoreCase("firefox")) {
//            driver = new FirefoxDriver();   // corrected here
//        } 
//        else {
//            driver = new ChromeDriver();
//        }
//
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//
//        Thread.sleep(1000);
//        driver.get(url);
//
//        driver.findElement(By.className("ico-login")).click();
//        driver.findElement(By.id("Email")).sendKeys(username);
//        driver.findElement(By.name("Password")).sendKeys(password);
//        driver.findElement(By.cssSelector(".button-1.login-button")).click();
//
//        Thread.sleep(3000);
//        driver.close();
//    }
//}
