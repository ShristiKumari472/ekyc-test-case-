package NewProdigiSign;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Aadhaar_Registration {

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
		    selectCertificateType.selectByValue("3");
		    
		    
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
            
	        
            
            
    		
	    }
	
}