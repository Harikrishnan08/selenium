package selenium1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tutorialpoint {

	
	public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        WebDriver driver=new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
	        Thread.sleep(2000);
        driver.findElement(By.name("fullname")).sendKeys("hari");
        driver.findElement(By.name("email")).sendKeys("hari@8765.com");
        driver.findElement(By.name("address")).sendKeys("95a,hari street,delhi");
        driver.findElement(By.name("password")).sendKeys("hari876543");
        driver.findElement(By.xpath("//*[@id=\"TextForm\"]/div[5]/input")).click();

         //checkbox
        
        driver.findElement(By.xpath("//*[@id=\"headingOne\"]/button")).click();
        driver.findElement(By.xpath("/html/body/main/div/div/div[1]/div/div[1]/div/div/ul/li[2]")).click();
        //driver.findElement(By.xpath("//*[@id=\"c_bs_1\"]")).click();
        driver.findElement(By.xpath("//span[@class='plus']")).click();
        driver.findElement(By.xpath("//span[@class='plus']")).click();
        driver.findElement(By.xpath("//*[@id=\"c_io_2\"]")).click();
        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        Thread.sleep(4000);
        

	}

}
