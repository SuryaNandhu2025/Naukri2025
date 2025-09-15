package TestPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import PagePackage.NaukriHomePage;
import PagePackage.NaukriLoginPage;
import PagePackage.NaukriRegister;

public class NaukriTestClass {
	
	
	WebDriver driver = new ChromeDriver();

	
	@BeforeMethod
	public void setup()
    {
		driver.get("https://www.naukri.com");
		driver.manage().window().maximize();
    }
	
	
	@Test(priority=1) //Title Verification of Register Page
	
	public void titleverification()
	{
		driver.get("https://www.naukri.com/registration/createAccount");
		driver.manage().window().maximize();
		
	     //actual title
		 String my_title = driver.getTitle();	
		 System.out.println("Title is"+my_title);
		 String expectedtitle = "Register on Naukri.com: Apply to Millions of Jobs Online";
		 Assert.assertTrue(my_title.contains(expectedtitle));	
	}
	
	@Test (priority=2)
	public void homepage()
	{
		NaukriHomePage frontpage = new NaukriHomePage(driver);
		frontpage.headerlinks();
		
	}
	
	
	@Test(priority=3)  //NaukriRegistration
	
	public void registerpagelink() throws InterruptedException
	{
		NaukriHomePage homepage = new NaukriHomePage(driver);
		NaukriRegister registerpage = new NaukriRegister(driver);
		homepage.register();
		Thread.sleep(5000);
		registerpage.setRegisterValues("Khushi", "kkgsr93@gmail.com", "khushi454", "8956457122");
		registerpage.scroll();
		registerpage.submit();
		
	}
	
	
	@Test(priority=4) //Naukri Loginpage
	
	public void loginpagelink() 
	{
		NaukriHomePage homepage = new NaukriHomePage(driver);
		NaukriLoginPage  loginpage = new NaukriLoginPage(driver);
		homepage.login();
		loginpage.setvalues("kkgsr93@gmail.com",  "khushi454");
		loginpage.loginsubmitbutton();
	}
		
	}
	
	
	


