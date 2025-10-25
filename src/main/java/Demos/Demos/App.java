package Demos.Demos;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        WebDriver driver = new FirefoxDriver();
        /*Navigation purpose*/
        driver.get("https://letcode.in/alert");
        /*Locators*/
        /*
         * 
         * ID, NAME, CSS, XPATH, TAGNAME, LINKTEXT, PARTIAL LINK TEXT,CLASSNAME
         * 
         * */
//        driver.findElement(By.id("APjFqb")).sendKeys("Hellos");
//        driver.findElement(By.name("q")).sendKeys("msd");
//        driver.findElement(By.linkText("About")).click();
//        driver.findElement(By.partialLinkText("Ab")).click();
        
//        List<WebElement>list = driver.findElements(By.className("MV3Tnb"));
//        for (WebElement webElement : list) {
//			System.out.println(webElement.getText());
//		}
//        driver.findElement(By.xpath("(//a[@class='MV3Tnb'])[1]")).click();
//        List<WebElement> a = driver.findElements(By.cssSelector("a[class='MV3Tnb']"));
//        for (WebElement webElement : a) {
//			System.out.println(webElement.getText());
//		}
//        driver.findElement(By.cssSelector("input[name='signin']")).click();
//        List<WebElement> tags = driver.findElements(By.tagName("div"));
//        for (WebElement webElement : tags) {
////			System.out.println(webElement.getText());
//        	System.out.println(webElement.getAttribute("class"));
//		}
//        List<WebElement> temp = driver.findElements(By.tagName("div"));
        /*Performing drop down operations*/
//        Select select = new Select(driver.findElement(By.xpath("//select[@class='form-control']")));
//        select.selectByVisibleText("Teacher");
//        select.selectByIndex(2);
//        select.selectByValue("stud");
//        driver.findElements(By.xpath("//select[@class='form-control']")).stream().filter(p->p.getAttribute("text").contains("Student")).findFirst().orElse(null).click();
//        driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
//        driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
        
        driver.findElement(By.xpath("//button[@class='button is-link']")).click();
        driver.switchTo().alert().accept();
    }
}
