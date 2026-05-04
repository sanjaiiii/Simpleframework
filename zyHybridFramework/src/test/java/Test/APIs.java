package Test;

import static Test.DriverScript.CONFIG;
import static Test.DriverScript.LOGS;
import static Test.DriverScript.OR;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class APIs {

	WebDriver driver;
	
	public String openbrowser(String Object, String Value) {
		
		LOGS.debug("Opening the Browser");
		LOGS.debug("object = " + CONFIG.getProperty(Object) + ". value = " + CONFIG.getProperty(Value) + ".");
		System.setProperty(CONFIG.getProperty(Object), CONFIG.getProperty(Value));
		driver = new ChromeDriver();
		
		return Constants.PASS;
	}
	
	public String loadpage(String Object, String Value) {
		
		LOGS.debug("Loading The URL");
		LOGS.debug("object = " + CONFIG.getProperty(Object) + ". value = No Value for the API"); 
		driver.get(CONFIG.getProperty(Object));
		driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
		return Constants.PASS;
	}
	
	public String login(String Object, String Value) {
		LOGS.debug("Logging In");
		LOGS.debug("object = " + CONFIG.getProperty(Object) + ". value = " + CONFIG.getProperty(Value) + ".");
		

		String [] objects = Object.split("\\|");
		String username = objects [0];
		String password = objects [1];
		String submitbutton = objects [2];
		
		String [] values = Value.split("\\|");
		String usernametext = values [0];
		String passwdtext = values [1];

		LOGS.debug("username object = "+username);
		LOGS.debug("password object = "+password);
		LOGS.debug("button object = "+submitbutton);
		LOGS.debug("username value = "+usernametext);
		LOGS.debug("password value = "+passwdtext);
		
			driver.findElement(By.id(OR.getProperty(username))).sendKeys(CONFIG.getProperty(usernametext));
			driver.manage().timeouts().implicitlyWait(10000, TimeUnit.MILLISECONDS);
			driver.findElement(By.id(OR.getProperty(password))).sendKeys(CONFIG.getProperty(passwdtext));
			driver.manage().timeouts().implicitlyWait(10000, TimeUnit.MILLISECONDS);
			driver.findElement(By.name(OR.getProperty(submitbutton))).click();
			driver.manage().timeouts().implicitlyWait(30000, TimeUnit.MILLISECONDS);
		driver.close();
		
		return Constants.PASS;
	}
}
