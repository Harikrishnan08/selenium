package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\harikrishnan.b\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//*[@id=\"navMenus\"]/li[3]")).click();
        driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[1]/input")).click();
        WebElement check=driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[5]/input"));
        if(check.isEnabled()) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}

	}

}
