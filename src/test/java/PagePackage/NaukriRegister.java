package PagePackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class NaukriRegister {

	WebDriver driver;
	

	By fullnamelink = By.xpath("//input[@placeholder='What is your name?']");
	By emailidlink = By.xpath("//input[@placeholder='Tell us your Email ID']");
	By passwordlink = By.xpath("//input[@id='password']");
    By mobilenumberlink = By.xpath("//input[@id='mobile']");
   // By experiencedworklink = By.xpath("//p[contains(text(), 'work experience')]");
	By fresherlink = By.xpath("/html/body/div/div/div/div[2]/div/div/div[1]/form/div[2]/div[4]/div[2]/div[2]/div[2]/p");
	//By uploadresumelink = By.xpath("//*[@id=\"root\"]/div/div/div[2]/div/div/div[1]/form/div[2]/div[5]/div[1]/div[1]/button");
	By registerbutton = By.xpath("//button[@type='submit']");
	
	
	
	public NaukriRegister(WebDriver driver)
	{
		this.driver = driver;
	}
	
	
	public void setRegisterValues(String fullname, String emailid,String password, String mobilenumber)
	{	
	    driver.findElement(fullnamelink).sendKeys(fullname);
		driver.findElement(emailidlink).sendKeys(emailid);
		driver.findElement(passwordlink).sendKeys(password);			
		driver.findElement(mobilenumberlink).sendKeys(mobilenumber);					
	}
	  
	public void scroll()
	  {
	     JavascriptExecutor js =(JavascriptExecutor)driver;
	   	 js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	    	 
	   }
	
	public void workstatus()
	{   
		
		//driver.findElement(experiencedworklink).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 

	    //WebElement uploadElement = driver.findElement(By.xpath("//button[contains(text(), 'Upload')]"));
		//uploadElement.sendKeys("D:\\Fileexample.PDF");
		
		//driver.findElement(uploadresumelink).sendKeys("D:/Fileexample.PDF");
		//driver.navigate().back();
		
		driver.findElement(fresherlink).click();
		
	}
	
	public void submit()
	{   
	
		driver.findElement(registerbutton).click();
	}
	
	
}
