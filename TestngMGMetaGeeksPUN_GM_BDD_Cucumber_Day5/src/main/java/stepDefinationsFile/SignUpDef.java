//package StepDefinations;
//
//import java.io.FileInputStream;
//import java.io.FileReader;
//import java.io.IOException;
//import java.util.Properties;
//
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import com.seleniumDay5.ExcelRead;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class SignUpDef{
//	WebDriver driver;
//	String col1=null;
//	String col2=null;
//	String username;
//	double phoneNumber;
//	public void Readcelldata() throws IOException {
// 
// 
//		
//	}
//	
//  @Given("the user must be in chrome browser")
//  public void init() throws IOException {
//	  driver=new ChromeDriver();
//	 
//		String value=null;
//		Workbook wb=null;
//		FileInputStream fis=new FileInputStream("C://Users//shaik.vajiya//eclipse-workspace//TestngMGMetaGeeksPUN_GM_BDD_Cucumber_Day4//src//dataSheet.xlsx");
//		wb=new XSSFWorkbook(fis);
//		Sheet sheet=wb.getSheetAt(0);
//		for(int i=1;i<=sheet.getLastRowNum();i++) {
//			Row row=sheet.getRow(i);
//			if(row==null) continue;
//			 username = row.getCell(0).getStringCellValue(); 
//			// Column 0 (A)//username
//			
//			 phoneNumber = row.getCell(1).getNumericCellValue();//password
//			
//		}
//		
//		
//		
//				
//	}
//  @Given("The user in the signup page")
//  public void homePage() {
//	 driver.manage().window().maximize();
//	 driver.get("https://www.bookswagon.com/login?q=signup");
//  }
// // String[] info=init();
//  @When("The user enter name and phoneNumber")
//    public void name() throws IOException, InterruptedException {
//	   
//	  Thread.sleep(2000);
//	  driver.findElement(By.xpath("//input[@id='ctl00_phBody_SignUp_txtName']")).sendKeys(username);
//	  Thread.sleep(2000);
//	  driver.findElement(By.xpath("//input[@id='ctl00_phBody_SignUp_txtEmail']")).sendKeys(phoneNumber);
//  }
//    
//  
//    
//  @When("The user click on i am not a robot")
//  public void robot() throws InterruptedException {
//	  //Thread.sleep(2000);
//	  //driver.findElement(By.xpath("//div[@class='recaptcha-checkbox-checkmark']")).click();
//	  Thread.sleep(45000);
//  }
//  @And("The user click on continue")
//  public void continueS() throws InterruptedException {
//	  Thread.sleep(10000);
//	  driver.findElement(By.xpath("//input[@name='ctl00$phBody$SignUp$btnContinue']")).click();
//	  
//	  
//  }
//  @Then("the user will enter in the website")
//  public void entered() {
//	  System.out.println("Entered");
//  }
//  
//	
//  
//	
//
//}
package stepDefinationsFile;
 
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
 
 
public class SignUpDef {
 
    WebDriver driver;
    @Given("the user must be in chrome browser")
    public void setup() throws IOException, InterruptedException {
         String[] j= InvokeBrowser();
         for(int i=0;i<j.length;i++) {
        	 String k=j[i];
        if(k.equalsIgnoreCase("chromeBrowser")) {
        	Thread.sleep(3000);
        	driver=new ChromeDriver();
        }
       
        else if(k.equalsIgnoreCase("Edge")) {
        	Thread.sleep(3000);
        	driver=new EdgeDriver();
        }else {
        	Thread.sleep(3000);
        	driver=new FirefoxDriver();
        }
         }
    }
    private String[] InvokeBrowser() throws IOException {
    	String[] browser=new String[3];
    	FileReader fr;
    	String path1="C:/Users/shaik.vajiya/eclipse-workspace/TestngMGMetaGeeksPUN_GM_BDD_Cucumber_Day5/TestData/dataone.properties";
    			 fr=new FileReader(path1);
    			 Properties p=new Properties();
    			 p.load(fr);
    			browser[0]= p.getProperty("Browser");
    			browser[1]= p.getProperty("Browser1");
    			browser[2]= p.getProperty("Browser2");
    			 return browser;
    			
		// TODO Auto-generated method stub
		
	}
	@Given("The user in the signup page")
    public void signup_page() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
        String baseURL = "https://www.bookswagon.com/login?q=signup";
        driver.get(baseURL);
    }
    @When("The user enters signup details from excel")
    public void enterSignupDetailsFromExcel() throws Exception {
 
        String filePath = "C://Users//shaik.vajiya//eclipse-workspace//TestngMGMetaGeeksPUN_GM_BDD_Cucumber_Day5//src//dataSheet.xlsx";
        String sheetName = "Sheet1";
 
        int rowCount = ExcelUtil.getRowCount(filePath, sheetName);
        for (int i = 1; i <= rowCount; i++) {
 
            String name = ExcelUtil.getCellData(filePath, sheetName, i, 0);
            String phoneno = ExcelUtil.getCellData(filePath, sheetName, i, 1);
 
            // Enter Name
            driver.findElement(By.xpath("//input[@id='ctl00_phBody_SignUp_txtName']")).clear();
            driver.findElement(By.xpath("//input[@id='ctl00_phBody_SignUp_txtName']")).sendKeys(name);
 
            // Enter Phone Number
            driver.findElement(By.xpath("//input[@id='ctl00_phBody_SignUp_txtEmail']")).clear();
            driver.findElement(By.xpath("//input[@id='ctl00_phBody_SignUp_txtEmail']")).sendKeys(phoneno);
            Thread.sleep(2000);
        }
    }
 
    @And("The user click on i am not a robot")
    public void clickRobot() throws InterruptedException {
        
        Thread.sleep(40000);
    }
 
    @And("The user click on continue")
    public void clickContinue() throws InterruptedException {
 
        Thread.sleep(2000);
        driver.findElement(
                By.xpath("//input[@name='ctl00$phBody$SignUp$btnContinue']"))
                .click();
    }
    
}