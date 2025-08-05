package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Buttons {

	
		public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        WebDriver driver=new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
	        Thread.sleep(2000);
	        
	        driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[5]/a")).click();
	        driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[1]")).click();
	        driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[3]")).click();
	        Thread.sleep(5000);
	        
	        WebElement buton=driver.findElement(By.xpath("//*[@id=\"welcomeDiv\"]"));
	        buton.click();
	        if(buton.isDisplayed())
	        {
	        	System.out.println(buton.getText());
	        }
	        
	        Actions ac=new Actions(driver);
	        WebElement doubleClick=driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[3]"));
	        ac.doubleClick(doubleClick).perform();
	        
	        WebElement RClick=driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[2]"));
	        ac.contextClick(RClick).perform();
	        if(RClick.isDisplayed())
	        {
	        	System.out.println(RClick.getText());
	        }
	        
	        
	        

	}

}
