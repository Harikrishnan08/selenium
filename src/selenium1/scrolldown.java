package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class scrolldown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://testsheepnz.github.io/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,3250)");
	    
	    driver.findElement(By.xpath("/html/body/section[3]/div/div[2]/div[6]/a/div")).click();
	   js.executeScript("window.scrollBy(0,1000)");
	   Thread.sleep(3000);
	   
	   driver.findElement(By.name("number1")).sendKeys("5");
	   driver.findElement(By.name("number2")).sendKeys("6");
	
	   Select drop=new Select(driver.findElement(By.name("selectOperation")));
	   drop.selectByVisibleText("Add");
	   
	   driver.findElement(By.xpath("//input[@value='Calculate']")).click();
	   
	   
	   Thread.sleep(4000);
	   driver.close();	
	}
	
	
}
