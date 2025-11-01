package basicsEdge;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.WebDriver;

public class Incognito2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EdgeOptions options=new EdgeOptions();
		options.addArguments("--incognito","--start-maximized");
		WebDriver driver=new EdgeDriver(options);
		
		driver.get("https:www.microsoft.com");

	}

}
