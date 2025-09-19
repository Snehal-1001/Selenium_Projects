package Selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

//import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC20_DataDriven 
{
	WebDriver driver;
  @Test(dataProvider="dp")
  public void f(String username, String password) throws InterruptedException
  {
	  String title = driver.getTitle();
	  System.out.println("Title is = "+title);
	  
	  Thread.sleep(2000);
	  
	  TC_19PageFactory_Login obj = PageFactory.initElements(driver, TC_19PageFactory_Login.class);
	  
	  obj.enterusername(username);
	  obj.enterpassword(password);
	  obj.login();
	  
  }
  @BeforeMethod
  public void beforeMethod()
  {
	  System.out.println("Before Method");
	  WebDriverManager.chromedriver().setup();
	  driver = new ChromeDriver();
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
	  String [][] data= new String[3][2];
	 // String projectPath = System.getProperty("user.dir");
	  File file1=new File("C:\\Users\\ICON ALEPHATA\\eclipse-workspace\\Selenium\\Practice_Purpose\\test-output\\data.xlsx");
	  FileInputStream fs = new FileInputStream(file1);
	  XSSFWorkbook  Workbook= new XSSFWorkbook(fs);
	  XSSFSheet worksheet=Workbook.getSheetAt(0);
	  int rowcount=worksheet.getPhysicalNumberOfRows();
	  System.out.println("rows:"+rowcount);
	  
	  for(int i=0;i<rowcount;i++)
	  {
		  data[i][0]=worksheet.getRow(i).getCell(0).getStringCellValue();
	
		  data[i][1]=worksheet.getRow(i).getCell(1).getStringCellValue();
	  }
	  Workbook.close();
	  return data;
	  
  }
  @BeforeClass
  public void beforeClass() {
	  System.out.println("Before class");
  }
 
  @AfterClass
  public void afterClass() {
	  System.out.println("After Class");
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
