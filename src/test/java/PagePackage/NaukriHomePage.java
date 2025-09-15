package PagePackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NaukriHomePage {
	
	
	WebDriver driver;
	
	By naukrilogolink = By.xpath("//*[@id=\"root\"]/div[4]/div[2]/a/img");
    By joblink = By.xpath("//div[text()='Jobs']");
    By companylink = By.xpath("//div[text()='Companies']");
	By loginlink = By.xpath("//*[@id=\"login_Layer\"]");
	By registerlink = By.xpath("//*[@id=\"register_Layer\"]");
	By foremployerslink = By.xpath("//div[text()='For employers']"); 
	

	public  NaukriHomePage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	public void headerlinks()
	{
		
		driver.findElement(naukrilogolink).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(joblink).click();
		
		
		driver.findElement(companylink).click();
	    driver.navigate().back();
	
		driver.findElement(foremployerslink).click();
	    driver.navigate().back();
				
	}
	
	public void login()
	{
		driver.findElement(loginlink).click();
	}
	
	
	public void register()
	{
		driver.findElement(registerlink).click();
	}
	
	
}
