package basicsfirefox;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PartialDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FirefoxOptions opt=new FirefoxOptions();
		WebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https:www.facebook.com");
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		driver.findElement(By.partialLinkText("AI")).click();;

	}

}
