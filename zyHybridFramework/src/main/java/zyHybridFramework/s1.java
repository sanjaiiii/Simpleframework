package zyHybridFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class s1 {

	public static void main(String[] args) { 
		
		
	}
		
	/*Explicit wait:
		 *
	              By using the Explicit Wait command, the WebDriver is directed to wait until a 
	              certain condition occurs before proceeding with executing the code
		 *        create an object for WebDriverWait class
		 *        pass driver instance and time limit as input
		 *        call until method
		 *        call conditions 
		 *  Note-> There are 18 Expected Conditions used with explicit wait      
			 
			 * code is correct: executes within time limit, it will proceed further, it wont wait for the completion of time limit
			 *
			 * code is wrong : wait for the completion of time limit, then it will throw up error 
			 */
			
			
		
		/*
		 Thread.sleep();
		It makes the current thread wait for a specified amount of time, 
		and makes the current thread to be moved from running queue to waiting queue

		Implicit wait();
		This method tells the webdriver to wait for the specified amount of time if the element is not available immediately, This will takes
		place until the browser is open. So it will be applicable for all the webelements as well.

		Explicit Wait().
		This wait is used to freeze the test execution till the time a particular condition is met or 
		a maximum time is lapses


		Fluent wait:
		This is the implementation of wait interface having its timeout and polling interval. Each fluent wait
		will determines maximum amount of time to wait for a condition and also the checking process 
		at the specified interval. It will also ignore the specified exception. 
		 */
		
			@Test
			public void hd()
			{
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\wwwsa\\Downloads\\chromedriver-v129\\chromedriver-win64\\chromedriver.exe");
		        ChromeDriver ob=new ChromeDriver();
				ob.get("http://www.google.com");
				WebDriverWait w= new WebDriverWait(ob,100);
				//title
				//w.until(ExpectedConditions.titleIs("yahoo"));
				//w.until(ExpectedConditions.titleContains("oo"));
				
				
				//ob.quit();
				
				//alert is present
				//w.until(ExpectedConditions.alertIsPresent());
				
				//element is visible or not
				//finding the element and checking whther it is visible or not 
			w.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Images")));
			
			
			//visibility of more elements
					// collecting, checking
					//w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.tagName("img")));
					
					//element : clickable or not 
					w.until(ExpectedConditions.elementToBeClickable(By.linkText("Images")));
					w.until(ExpectedConditions.elementToBeSelected(By.linkText("Images")));
					
			}
			
					

	
	
}
	

