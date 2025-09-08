package ProdigiSign;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApplyLogin_VideoRecording_UAT {
	
public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions options = new ChromeOptions(); // This is use chrome option like allow ,block ask me before allow 
        options.addArguments("--use-fake-ui-for-media-stream"); // Automatically accept camera/mic permission pop-ups
        options.addArguments("--disable-notifications"); // Disable any browser notifications
		
		//Applicant_Login
		
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://uatapply.prodigisign.org/");
		
		
		// Enter the PAN eKYC
		driver.findElement(By.id("uKycId")).sendKeys("70457740337506@mobile.prodigisign");
		
		// eKYC PIN
		driver.findElement(By.id("uKycPin")).sendKeys("123456");
		
		//click sendOTP
		driver.findElement(By.id("sendOtp")).click();
		
		Thread.sleep(5000);
		
		//Enter OTP
		driver.findElement(By.id("uOTP")).sendKeys("123456");
		
		// click login button 
		driver.findElement(By.id("loginbtn")).click();
		
		
		
		//System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
		
		
		
		// try code 
		
		try {
            
            // Define the XPath to locate the last video link in the 'Video' column
            // Assuming the 'Video' column has <a> tags inside <td> elements
            String lastVideoLinkXPath = "//table//tr[td/a[contains(text(),'Video')]]//td[contains(.,'Video')]//a[last()]";

            // Wait for the last video link to be clickable
            WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(05));
            WebElement lastVideoLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(lastVideoLinkXPath)));

            // Click the last video link
            lastVideoLink.click();

            // Additional actions if needed
            System.out.println("Clicked the last video link in the table.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            
        	System.out.println("Video");
        }
    
		
		
		try {
            Thread.sleep(1000); // Adjust the sleep time as needed
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Scroll to the bottom of the page using JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        // Additional actions can be added here if needed
        System.out.println("Scrolled to the bottom of the page.");
		
      Thread.sleep(1000);
		
      
      
      // Start button click 
        driver.findElement(By.id("start")).click();
        Thread.sleep(2000);
        
       
        // record button 
        driver.findElement(By.id("record")).click();
        
        // wait for 26 sec 
        Thread.sleep(26000);
        
        // Submit button click 
       driver.findElement(By.xpath("//button[text()='Submit']")).click();
       
       Thread.sleep(26000);
       //Click Done 
       WebElement Done = driver.findElement(By.xpath("//button[text()='Done']")); 
       Done.click();
      
       
       //Go to order list
       
       
       
       WebElement OrderList = driver.findElement(By.xpath("//a[text()='Go to Order List']")); 
       OrderList.click();
       
    

}

}
