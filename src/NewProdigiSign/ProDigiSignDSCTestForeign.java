package NewProdigiSign;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProDigiSignDSCTestForeign {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		   driver.manage().window().maximize();
	        driver.get("https://v2-uat-applydsc.prodigisign.org/buydsc");
	     

	       

	        // Locate dropdown using correct XPath
	        WebElement userTypeDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@formcontrolname='userType']")));

	        // Select "Foreign Individual"
	        Select select = new Select(userTypeDropdown);
	        select.selectByValue("2");

	        System.out.println("Foreign Individual selected successfully.");
	        //driver.quit();
	        
	        // Select "Certificate Type" - Encryption
		    WebElement certificateTypeDropdown = driver.findElement(By.xpath("//select[@formcontrolname='certificateType']"));
		    Select selectCertificateType = new Select(certificateTypeDropdown);
		    selectCertificateType.selectByValue("1");
		    
		    
		 // Select "Token Type" - e.g., Crypto Token
		    WebElement tokenTypeDropdown = driver.findElement(By.xpath("//select[@formcontrolname='tokenType']"));
		    Select selectTokenType = new Select(tokenTypeDropdown);
		    selectTokenType.selectByValue("2");
         
		    
		  // Select "AssistedType" -eg ,required assisted
		    WebElement AssistedTypeDropdwon = driver.findElement(By.xpath("//select[@formcontrolname='assistedType']"));
		    Select selectAssistedType= new Select(AssistedTypeDropdwon);
		    selectAssistedType.selectByValue("2");
		     Thread.sleep(2000);
		     
		     //JavascriptExecutor js = (JavascriptExecutor) driver;
		     // js.executeScript("window.scrollBy(0, 9000);"); // Scrolls down by 300 pixels
		     
		  // Scroll to the bottom of the page using JavaScript
		     JavascriptExecutor js = (JavascriptExecutor) driver;
		     js.executeScript("window.scrollTo(0, document.body.scrollHeight * 0.2);");

		     // Optional: wait to ensure the page finishes loading any lazy content
		     Thread.sleep(2000); // Not recommended in real tests — use WebDriverWait instead

		     // Additional actions can be added here
		     System.out.println("Scrolled to the bottom of the page.");
		    
		    // click Proceed To Next
		    WebElement proceedButton = driver.findElement(By.xpath("//button//span[contains(text(), 'Proceed To Next')]"));
           proceedButton.click();
           
        // Locate the email input field by formcontrolname
           WebElement emailInput = driver.findElement(By.cssSelector("input[formcontrolname='emailAddress']"));

           // Enter an email ID
           emailInput.sendKeys("shristi@gmail.com");
           Thread.sleep(2000);
           
         //click login button 
           WebElement loginButton = driver.findElement(By.xpath("//span[normalize-space()='Login']"));
           loginButton.click();
           
           Thread.sleep(4000);
           
           driver.findElements(By.cssSelector("input.otp-input")).get(0).sendKeys("1");
           driver.findElements(By.cssSelector("input.otp-input")).get(1).sendKeys("2");
           driver.findElements(By.cssSelector("input.otp-input")).get(2).sendKeys("3");
           driver.findElements(By.cssSelector("input.otp-input")).get(3).sendKeys("4");
           driver.findElements(By.cssSelector("input.otp-input")).get(4).sendKeys("5");
           driver.findElements(By.cssSelector("input.otp-input")).get(5).sendKeys("6");
           
           
           
           Thread.sleep(7000);
          // Click Proceed button
           driver.findElement(By.xpath("//button[.//span[text()='Proceed ']]")).click();
           Thread.sleep(8000);
           
           //Main Page 
           
           driver.findElement(By.xpath("//button[.//span[text()='Proceed To Next ']]")).click();
           Thread.sleep(5000);
           
           // Enter Passport Number 
           driver.findElement(By.xpath("//input[@formcontrolname='passportNo']")).sendKeys("123456SHR");
   
          // Enter the Name 
           driver.findElement(By.xpath("//input[@placeholder='Name as per Passport']")).sendKeys("Shristi");
            
         // Enter the DOB
           driver.findElement(By.xpath("//input[@placeholder='yyyy-mm-dd']")).sendKeys("1999-08-09");
   		
        // Enter the ekycpin
           driver.findElement(By.xpath("//input[@formcontrolname='eKycPin']")).sendKeys("1A345a");
           
           Thread.sleep(1000);
        //click Proceed to next button 
           driver.findElement(By.xpath("//button[text()='Verify & Next']")).click();
           
          // Enter the Mobile Number 
           driver.findElement(By.xpath("//input[@placeholder='Mobile Number']")).sendKeys("8299825726");
              
          // Enter the BP Code 
           driver.findElement(By.xpath("//input[@formcontrolname='bpCode']")).sendKeys("PRO67796");
           
        // Enter the Zip code
           driver.findElement(By.xpath("//input[@placeholder='Zip code']")).sendKeys("77777");
            
           Thread.sleep(1000); 
           
        // Enter the Address
           
           driver.findElement(By.xpath("//textarea[@formcontrolname='address']")).sendKeys("Deepmala maam house");

        /* Select country code 
		    WebElement Countrydropdwon = driver.findElement(By.xpath("//select[@formcontrolname='country']"));
		    Select CountrySelectIndia = new Select(Countrydropdwon);
		    selectCertificateType.selectByValue("IN"); 
		   */ 
		    //click to Confirm & Next
           Thread.sleep(500);
            
		    driver.findElement(By.xpath("//button[text()='Confirm & Next']")).click();  
		    
		 
           
		 // --- Upload Address proof ---
		    WebElement addressProof = driver.findElement(By.xpath("(//input[@type='file'])[1]"));
		    addressProof.sendKeys("C:\\Users\\shris\\Downloads\\printpg.pdf");
		    
		 // --- Upload  Identity Proof ---
		    WebElement IdentityProof = driver.findElement(By.xpath("(//input[@type='file'])[2]"));
		    IdentityProof.sendKeys("C:\\Users\\shris\\Downloads\\printpg.pdf");
		    
		 // --- Upload Applicant Photo ---
		    WebElement ApplicantPhoto = driver.findElement(By.xpath("(//input[@type='file'])[3]"));
		    ApplicantPhoto.sendKeys("C:\\Users\\shris\\Downloads\\PNGphoto.jpeg");
            Thread.sleep(500);
            
		    driver.findElement(By.xpath("//button[text()='Confirm & Next']")).click();  
		    
		    
		    
		    
	    }
	
}
