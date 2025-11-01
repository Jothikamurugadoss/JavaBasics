package basicsfirefox;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Launch3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FirefoxOptions opt=new FirefoxOptions();
		opt.addArguments("--headless");
		FirefoxDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https:www.firefox.com");
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		driver.navigate().to("https:www.amazon.com");
		driver.getCurrentUrl();
		driver.navigate().refresh();
		driver.navigate().back();
		driver.navigate().forward();
		
		driver.switchTo().newWindow(WindowType.TAB).navigate().to("https:www.facebook.com");
		
	}

}
