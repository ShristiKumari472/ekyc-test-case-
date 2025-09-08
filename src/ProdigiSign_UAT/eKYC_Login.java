package ProdigiSign_UAT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class eKYC_Login {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://uatapply.prodigisign.org/");
		
//  Applicant Login
		
		// Enter eKYC ID
	    driver.findElement(By.id("uKycId")).sendKeys("CHNPD2893L@pan.prodigisign");
	    
	    // Enter eKYC PIN
	    driver.findElement(By.id("uKycPin")).sendKeys("123456");
	    
	    // Click on Send OTP
	    WebElement selectSignatory=driver.findElement(By.xpath("//button[contains(text(),'Send OTP')]"));
	    selectSignatory.click();
	
	    Thread.sleep(5000);
	    
	    // Enter OTP
	    driver.findElement(By.id("uOTP")).sendKeys("123456");
	    
	    // Click on Login button
	    WebElement login=driver.findElement(By.id("loginbtn"));
	    login.click();
	}

}