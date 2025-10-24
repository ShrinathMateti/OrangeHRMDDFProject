package com.basePagePack;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class TestBaseClass {
	
	public static WebDriver driver;
	public static Properties config;
	public static Properties OR;
	
	@BeforeTest
	public static void beforeTest() throws IOException {
		
		config = new Properties();
		
		FileInputStream fis = new FileInputStream("C:\\Users\\shrin\\eclipse-workspace\\OrangeHRMDDFProject\\src\\main\\java\\com\\propertyFilesPack\\config.properties");
		
		config.load(fis);
		
		OR = new Properties();
		
		FileInputStream fiss = new FileInputStream("C:\\Users\\shrin\\eclipse-workspace\\OrangeHRMDDFProject\\src\\main\\java\\com\\propertyFilesPack\\OR.properties");
		
		OR.load(fiss);
		
		if(config.getProperty("browser").equals("firefox")) {
			driver = new FirefoxDriver();
		}else {
			System.out.println("Unable to locate firefox browser");
		}
		
		driver.manage().window().maximize();
	}
	
	@AfterTest
	public static void afterTest() {
		//close browser
//		driver.quit();
	}

}
