package ProdigiSign_UAT;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Track_DSC_Status {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://uatapply.prodigisign.org/");

// Home-page
		
		//Click on DSC Application Status
		WebElement dscStatus=driver.findElement(By.xpath("//a[normalize-space()='DSC Application Status']"));
		dscStatus.click();
		
// Track DSC Page
		
		// Enter PID
		driver.findElement(By.id("pPID")).sendKeys("10437979");
		
		// Click on "Send OTP"
		WebElement otpBtn=driver.findElement(By.xpath("//a[contains(text(),'Send OTP')]"));
		otpBtn.click();
		
		// Click on "OK" button of popup
	    WebElement OK_Btn=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	    OK_Btn.click();
	    
	    // Enter the OTP
	    driver.findElement(By.id("uOTP")).sendKeys("123456");
	    
	    // Click "Track DSC Status" button
	    WebElement trackDSC_Btn=driver.findElement(By.id("registerBtn"));
	    trackDSC_Btn.click();
	    
	    // Click on "Record Video" button
	    WebElement recordVdo_Btn=driver.findElement(By.xpath("//a[contains(text(),'Record Video')]"));
	    recordVdo_Btn.click();
	}

}


