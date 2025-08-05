package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


class Add{

	public void add(WebDriver driver) throws InterruptedException {
		
		 driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/span[1]/button")).click();
	        Thread.sleep(5000);
	        driver.findElement(By.xpath("//input[@id='firstname']")).sendKeys("harii");
	        
	        driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("krihh");
	       
	        driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("krishh2@899.com");
	        
	        driver.findElement(By.xpath("//*[@id=\"age\"]")).sendKeys("3554");
	      
	        driver.findElement(By.xpath("//*[@id=\"salary\"]")).sendKeys("9876543210987654398765498765433444000");
	        
	        driver.findElement(By.xpath("//*[@id=\"deparment\"]")).sendKeys("testing");
	        
	        driver.findElement(By.xpath("//*[@id=\"RegisterForm\"]/div[2]/input")).click();
		
	}
	
}
class Del
{

	public void del(WebDriver driver) throws InterruptedException {
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[2]")).click();
		Thread.sleep(2000);
	}
	
}

class Edit
{

	public void edit(WebDriver driver) throws InterruptedException {
		// TODO Auto-generated method stub
		driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[1]/td[7]/a[1]")).click();
		Thread.sleep(3000);
		 driver.findElement(By.xpath("/html/body/main/div/div/div[4]/div/div/form/div[1]/div[1]/div/input")).sendKeys("hafjbxy");
		 driver.findElement(By.xpath("//input[@value='Submit']")).click();
	}
	
}

public class Webtables {
 
	public static void main(String[] args) throws InterruptedException {
		
		Add obj=new Add();
		Del d=new Del();
		Edit e=new Edit();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
        Thread.sleep(2000);
       
        driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[4]/a")).click();
        
        obj.add(driver);
        d.del(driver);
       e.edit(driver);
        Thread.sleep(2000);
        
        

	}

}
