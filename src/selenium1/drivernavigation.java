package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class drivernavigation {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://workspace.google.com/intl/en-US/gmail/");
		driver.manage().window().maximize();	
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/header/div/div[5]/gws-dropdown-button/div")).click();
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/header/div/div[5]/gws-dropdown-button/a[1]/span")).click();
		driver.findElement(By.name("firstName")).sendKeys("hari");
		driver.findElement(By.name("lastName")).sendKeys("krishh");
		driver.findElement(By.xpath("//span[@jsname='V67aGc']")).click();	
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[2]/div/div/div/form/span/section/div/div/div[1]/div[1]/div[1]/div/div[1]/div/div[1]/div")).click();
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/c-wiz/div/div[2]/div/div/div/form/span/section/div/div/div[1]/div[1]/div[1]/div/div[1]/div/div[2]/ul/li[5]")).click();
		
		
		
		
		driver.close();
		
	
	}

}
