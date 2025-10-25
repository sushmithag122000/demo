package Demos.Demos;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://play2.automationcamp.ir/");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("button[onclick='alertfunction()']")).click();
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		
	}
}
