package PagePackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NaukriLoginPage {
	
	WebDriver driver;
	
	
	
	//Loginpagelinks
	
	By usernamefield = By.xpath("//input[@placeholder='Enter your active Email ID / Username']");                      
	By passwordfield = By.xpath("//input[@type='password']");
	By forgotpassword = By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[4]/a");
	By loginbutton = By.xpath("//*[@id=\"root\"]/div[4]/div[2]/div/div/div[2]/div/form/div[6]/button");
	
	public  NaukriLoginPage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	
	public void setvalues(String email,String password)
	{
		driver.findElement( usernamefield).sendKeys(email);
		driver.findElement(passwordfield).sendKeys(password);
	}
	
	public void forgetpass()
	{
	    driver.findElement(forgotpassword).click();
	    driver.navigate().back();
	}
	
	public void loginsubmitbutton()
	{
		driver.findElement(loginbutton).click();
	}
	
}
