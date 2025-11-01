package basicsfirefox;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.WebDriver;

public class Incognito3 { //not maximized-error

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FirefoxOptions opt=new FirefoxOptions();
		opt.addArguments("--incognito","--start-maximized");
		WebDriver driver=new FirefoxDriver(opt);
		driver.get("https://www.firefox.com/");

	}

}
