package basicswebbrowser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;

public class Incognito {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--incognito","--start-maximized");
		WebDriver driver= new ChromeDriver(opt);
		driver.get("https:www.google.com");
		
	}


}