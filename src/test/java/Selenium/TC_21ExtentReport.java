package Selenium;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_21ExtentReport
{
	WebDriver driver;
	String projectpath=System.getProperty("user.dir")  ;
	@Test(dataProvider = "dp")
	public void f(String username, String password) throws IOException, InterruptedException
	{
		String title = driver.getTitle();
		System.out.println("Title is = "+title);
		
		ExtentReports extent = new ExtentReports();
		String reportpath= projectpath+"\\Augreport.html";
		ExtentSparkReporter spark = new ExtentSparkReporter(reportpath);
		extent.attachReporter(spark);
		ExtentTest test = extent.createTest("Verify the title of page");
		
		
		File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String dest= projectpath+"\\screenshot1.png";
		File destfile = new File(dest);
		FileUtils.copyFile(scr,destfile);
		test.addScreenCaptureFromPath(dest);
		if (title.equals("OrangeHRM")) {
			test.pass("Title is matched")
			    .addScreenCaptureFromPath(dest, "Matched Title Screenshot");
		} else {
			test.fail("Title is not matched")
			    .addScreenCaptureFromPath(dest, "Title Mismatch Screenshot");
		}
		extent.flush();
		Thread.sleep(2000);
		
		TC_19PageFactory_Login obj=PageFactory.initElements(driver,TC_19PageFactory_Login.class);
		obj.enterpassword(username);
		obj.enterpassword(password);
		obj.login();
	}
		
		@BeforeMethod
		public void beforeMethod()
		{
			System.out.println("Before Method");
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		}
		@AfterMethod
		public void afterMethod()
		{
			System.out.println("After Method");
			driver.quit();
		}
		@DataProvider
		public Object[][] dp() throws IOException
		{
			String [][] data = new String [3][2];
			File file1=new File("C:\\Users\\ICON ALEPHATA\\eclipse-workspace\\Selenium\\Practice_Purpose\\data1.xlsx");
			FileInputStream fs = new FileInputStream(file1);
			XSSFWorkbook workbook = new XSSFWorkbook(fs);
			XSSFSheet worksheet = workbook.getSheetAt(0);
			int rowcount = worksheet.getPhysicalNumberOfRows();
			System.out.println("rows"+rowcount);
			
			for(int i=0;i<rowcount;i++)
			{
				data[i][0]=worksheet.getRow(i).getCell(0).getStringCellValue();
				
				data[i][1]=worksheet.getRow(i).getCell(1).getStringCellValue();
				
			}
			workbook.close();
			return data;
			
			
		}
		@BeforeClass
		public void beforeclass()
		{
			System.out.println("Before Class");
		}
		@AfterClass
		public void afterclass()
		{
			System.out.println("After class");
		}
		 @BeforeTest
		  public void beforeTest() {
			  System.out.println("Before Test");
		  }
		 
		  @AfterTest
		  public void afterTest() {
			  System.out.println("After Test");
		  }
		 
		  @BeforeSuite
		  public void beforeSuite() {
			  System.out.println("Before Suite");
		  }
		 
		  @AfterSuite
		  public void afterSuite() {
			  System.out.println("After Suite");
		  }
}