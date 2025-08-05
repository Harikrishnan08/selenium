package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class frames {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
        WebElement p = driver.findElement(By.linkText("Hovers"));
		Actions a = new Actions(driver);
		a.moveToElement(p).perform();
		
		
		
	    driver.findElement(By.linkText("Frames")).click();
	    driver.findElement(By.linkText("iFrame")).click();
	    
	    
	    WebElement str=driver.findElement(By.xpath("/html/body/div[4]/div/div"));
	    System.out.println(str.getText());
	
	    
	    Thread.sleep(2000);

	}

}
