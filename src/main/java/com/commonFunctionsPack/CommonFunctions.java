package com.commonFunctionsPack;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;

import com.basePagePack.TestBaseClass;

public class CommonFunctions extends TestBaseClass {

	public static void login() throws IOException, InterruptedException {
		
		driver.get(config.getProperty("url"));
		
		FileInputStream fi = new FileInputStream("C:\\Users\\shrin\\eclipse-workspace\\OrangeHRMDDFProject\\src\\main\\java\\com\\testDataPack\\TestData.xls");
		
		HSSFWorkbook workbook = new HSSFWorkbook(fi);
		
		HSSFSheet sheet = workbook.getSheetAt(0);
		
		for(int i=1;i<=sheet.getLastRowNum();i++) {
			
            String username = sheet.getRow(i).getCell(1).getStringCellValue();
			
			String password = sheet.getRow(i).getCell(2).getStringCellValue();
			
			getObject("username").clear();
			
			getObject("password").clear();
			
		    getObject("username").sendKeys(username);
			
		    getObject("password").sendKeys(password);
		    
		    getObject("login").click();
		    
            Thread.sleep(4000);
		    
		    try {
		    	
		    	String title = driver.getTitle();
		    	
		    	Assert.assertEquals(title, "OrangeHRM");
		    	
		    	sheet.getRow(i).createCell(3).setCellValue("pass");
		    	
		    	getObject("logout").click();
		    	
		    	Thread.sleep(5000);
		    	
		    }catch(AssertionError e)
		    {   
		    	 
		    	System.out.println("Invalid Credentials");
		    	
		    	Thread.sleep(4000);
		    	
		    	sheet.getRow(i).createCell(3).setCellValue("fail");
		    	
		    	takeScreenshot(username);
		    	
		    	
		    }
			
		}
		
       FileOutputStream fos = new FileOutputStream("C:\\Users\\shrin\\eclipse-workspace\\OrangeHRMDDFProject\\src\\main\\java\\com\\testDataPack\\TestData.xls");
		
		workbook.write(fos);
		
		fos.close();
		
		workbook.close();
		
	}

	public static WebElement getObject(String xpathvalue) {
		return driver.findElement(By.xpath(OR.getProperty(xpathvalue)));
	}
	
    public static void takeScreenshot(String username) throws IOException {
		
		File desired_location = new File(config.getProperty("ScreenshotPath")+" - Wrong! Username or Password of - " + username + "-" + ".png") ;
		
		File copy_screenshot  = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(copy_screenshot,desired_location);
	}
	
}
