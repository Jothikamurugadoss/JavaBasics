package basicswebbrowser;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class Launch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless");
		ChromeDriver driver=new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.get("https:www.google.com");
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		driver.navigate().to("https:www.facebook.com/");
		System.out.println(driver.getCurrentUrl());
		driver.navigate().back();
		driver.navigate().refresh();
		driver.navigate().forward();
		
		driver.switchTo().newWindow(WindowType.TAB).navigate().to("https.www.google.com");
		driver.close();
	}

	

}
