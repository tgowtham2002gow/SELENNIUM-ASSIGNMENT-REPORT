package week2_day2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys("Gowtham");
		driver.findElement(By.name("lastname")).sendKeys("2806");
		driver.findElement(By.name("reg_email__")).sendKeys("6384952288");
		driver.findElement(By.name("reg_passwd__")).sendKeys("12345678910");
		//driver.findElement(By.name("sex").value("2")).click(2);
		driver.findElement(By.cssSelector("input[name='sex'][value='2']")).click();
		//driver.findElement(By.xpath(//*[@id="day"]/option[28])).click();
		new Select(driver.findElement(By.id("day"))).selectByVisibleText("28");
		new Select(driver.findElement(By.id("month"))).selectByVisibleText("jan");
		new Select(driver.findElement(By.id("year"))).selectByVisibleText("2002");
		
		
		
	}

}
