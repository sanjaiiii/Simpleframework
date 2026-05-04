package Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;



public class DriverScript {

	public static Logger LOGS;
	public static FileInputStream  fis;
	public static Properties OR;
	public static Properties CONFIG;
	public static APIs apis;
	public static  Method[] method;
	public static int totalapis;
	public static XcelReader xcelfile;
	
	public static void main(String[] args) throws IOException, IllegalAccessException, IllegalArgumentException, InvocationTargetException  {
		
		 LOGS = Logger.getLogger("SanjayLogger");
		 PropertyConfigurator.configure("./src/test/java/Config/log4j.properties");
		 
		 LOGS.debug("OR Property file loaded");
		 FileInputStream  fis = new FileInputStream("./src/test/java/Config/or.properties");
         OR = new Properties();
         OR.load(fis);
         fis.close();
         
         LOGS.debug("Config Property file loaded");
         fis = new FileInputStream("./src/test/java/Config/config.properties");
         CONFIG = new Properties();
         CONFIG.load(fis);
         fis.close();
         
        apis = new APIs();
        method = apis.getClass().getMethods();
        totalapis=method.length;
 		LOGS.debug("All the APIs loaded");
 		
 	   xcelfile = new XcelReader("C:\\Eclipse\\zyHybridFramework\\src\\test\\java\\Excel\\xcel1.xlsx");
 	  LOGS.debug("My Contact Form Loaded");
 	  
 	  int totalrows= xcelfile.GetTotalRows(Constants.SHEET_NAME);
 	  if(totalrows==0) {LOGS.error("No data in the test steps sheet");}
 	  
 	 for (int index = 2; index <= totalrows; index++ ) {
 		 
 		 String currentapi = xcelfile.getCellValue(Constants.SHEET_NAME, Constants.API, index);
 		String currentobject = xcelfile.getCellValue(Constants.SHEET_NAME, Constants.OBJECT, index);
 		String currentvalue = xcelfile.getCellValue(Constants.SHEET_NAME, Constants.VALUE, index);
 		 
 		if(currentapi != null) {
 			
 			for(int apiindex=0; apiindex < totalapis; apiindex++) {
 				 
 			if(method[apiindex].getName().equals(currentapi)) {
 				
 				if(method[apiindex].invoke(apis,currentobject,currentvalue).equals(Constants.FAIL)) {
 					xcelfile.setCellValue(Constants.SHEET_NAME,Constants.RESULT,index,Constants.FAIL);
 				
 				}else {
 					xcelfile.setCellValue(Constants.SHEET_NAME,Constants.RESULT,index,Constants.PASS);
 				}
 			}	
 				
 			}
 		}
 		
 	 }
 	  
 	  
 	  
         
	}

}
