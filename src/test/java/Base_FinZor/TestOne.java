package Base_FinZor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestOne {

	public static void main(String[] args) throws InterruptedException {


		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement FromTextfld = driver.findElement(By.xpath("(//div[contains(text(),'From')])[1]"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(FromTextfld));
	

		FromTextfld.sendKeys("Chennai");
		WebElement element=driver.findElement(By.xpath("(//div[contains(@class, 'listText') and contains(text(), 'Chennai')])[12]"));

		wait.until(ExpectedConditions.visibilityOf(element));
		element.click();
		
		
		
		
		
		
	}

}
