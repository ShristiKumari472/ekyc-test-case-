package ProdigiSign;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Complete_eSign {
	
public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions options = new ChromeOptions(); // This is use chrome option like allow ,block ask me before allow 
        options.addArguments("--use-fake-ui-for-media-stream"); // Automatically accept camera/mic permission pop-ups
        options.addArguments("--disable-notifications"); // Disable any browser notifications
		
		//Applicant_Login
		
		WebDriver driver=new ChromeDriver(options);
		
		driver.get("https://uatapply.prodigisign.org/");
		driver.manage().window().maximize(); // Max the Size of Screen 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
		
		
		
		//Dashboard
		
		// click the complete esign button 
		try {

        // Locate all tables on the page
        List<WebElement> tables = driver.findElements(By.tagName("table"));

        // Loop through each table
        for (WebElement table : tables) {
            // Within each table, locate the 'Complete eSign' button (assuming a unique identifier like text or class)
            List<WebElement> buttons = table.findElements(By.xpath("(//button[contains(text(), 'Complete eSign')])[1]"));

            // Click the last 'Complete eSign' button in the table, if it exists
            if (!buttons.isEmpty()) {
                WebElement lastButton = buttons.get(buttons.size() - 1);
                lastButton.click();

                // Optional: Wait or perform actions after clicking, if necessary
                Thread.sleep(1000); // Adjust the wait time as needed
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        
    }
	Thread.sleep(1000);
		
		//  eSignDSCForm&SubscriberAgreement button click 
		
		    WebElement eSignDSCButton = driver.findElement(By.xpath("(//button[text()='eSign DSC Form & Subscriber Agreement'])[1]"));
		   eSignDSCButton.click();
		 
			Thread.sleep(27000);
		 
		 //eSign Complete OK  Click
		 WebElement OKbutton = driver.findElement(By.xpath("//button[text()='OK']"));
		 OKbutton.click();
		 
		 Thread.sleep(1000);
		 
         
		// Pay button click 
		 
		// click the complete esign button 
			try {

	        // Locate all tables on the page
	        List<WebElement> tables = driver.findElements(By.tagName("table"));

	        // Loop through each table
	        for (WebElement table : tables) {
	            // Within each table, locate the 'Complete eSign' button (assuming a unique identifier like text or class)
	            List<WebElement> buttons = table.findElements(By.xpath("(//button[contains(text(), 'Pay')])[1]"));

	            // Click the last 'Complete eSign' button in the table, if it exists
	            if (!buttons.isEmpty()) {
	                WebElement lastButton1 = buttons.get(buttons.size() - 1);
	                lastButton1.click();

	                // Optional: Wait or perform actions after clicking, if necessary
	                Thread.sleep(1000); // Adjust the wait time as needed
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        
	    }
			
			
			Thread.sleep(1000);
			 // Total transaction amount Proceed button Click
			
			 WebElement Proceed = driver.findElement(By.xpath("//button[text()='Proceed']"));
			 Proceed.click();	
			
			 Thread.sleep(1000);
			 // Select Payment Gateway
			 driver.findElement(By.id("submitPaymentModeBtn")).click();

			 Thread.sleep(5000);
			 // click the Prepaid, Debit and Credit Cards
			 
			 WebElement PaymentOption = driver.findElement(By.xpath("//p[text()='Prepaid, Debit and Credit Cards']"));
			 PaymentOption.click(); 
			 
			 Thread.sleep(5000);
			 
			/* //cardNumber details 
			 try {
		           
		            // Switch to the iframe containing the payment fields
		            driver.switchTo().frame(driver.findElement(By.className("ptm-card-iframe")));

		            // Locate the card number field and enter the card number
		            WebElement cardNumberField = driver.findElement(By.id("cardNumber"));
		            cardNumberField.sendKeys("4111-1111-1111-1111");

		            // Locate the expiration month field and enter the month (e.g., "12" for December)
		            WebElement expirationMonthField = driver.findElement(By.id("cardExpirationMonth"));
		            expirationMonthField.sendKeys("12");

		            // Locate the expiration year field and enter the year (e.g., "2029")
		            WebElement expirationYearField = driver.findElement(By.id("cardExpirationYear"));
		            expirationYearField.sendKeys("29");
		            
		            
		         // Locate the expiration year field and enter the cvv 
		            WebElement CvvField = driver.findElement(By.id("cvv"));
		            CvvField.sendKeys("123");
		            
		            

		            // Switch back to the main content if needed
		            driver.switchTo().defaultContent();
		        } finally {
		            System.out.println("complate details ");
		        }
			
            
			 
			 
			 //pay
			 WebElement payButton = driver.findElement(By.xpath("//button[@id='checkout-button']"));
             
			 
		Thread.sleep(10000);
			 
			//Successful
		 try {
	      

	            // Wait until the "Successful" button is clickable
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));;
	            WebElement successButton = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//button[@class='btn btnd' and @onclick='submitSuccess()']")
	            ));

	            // Click the "Successful" button
	            successButton.click();

	            System.out.println("Successful button clicked!");

	        } catch (Exception e) {
	            e.printStackTrace();

}
		 
		 
		 WebElement GoToOrderList = driver.findElement(By.id("//a[text()='Go to Order List']"));
		 GoToOrderList.click();
		
		 
	*/
			 try {
			 
              WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			 
			 // Fill card details
              driver.switchTo().frame(driver.findElement(By.className("ptm-card-iframe")));
	            WebElement cardNumber = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.id("cardNumber"))); // Replace with actual ID or XPath
	            cardNumber.sendKeys("4111-1111-1111-1111");

	            WebElement expiryMonth = driver.findElement(By.id("cardExpirationMonth")); // Replace with actual locator
	            expiryMonth.sendKeys("11");

	            WebElement expiryYear = driver.findElement(By.id("cardExpirationYear")); // Replace with actual locator
	            expiryYear.sendKeys("29");

	            WebElement cvv = driver.findElement(By.id("cvv")); // Replace with actual locator
	            cvv.sendKeys("123");
                 Thread.sleep(2000);
                 
                 WebElement payButton = driver.findElement(By.xpath("//button[starts-with(text(), 'Pay ')]"));
                 payButton.click();
	            // Wait for the new tab to open
	            Thread.sleep(3000); // Alternatively, use an explicit wait if there's a specific condition

	            // Switch to the new tab
	            String currentTab = driver.getWindowHandle();
	            Set<String> allTabs = driver.getWindowHandles();

	            for (String tab : allTabs) {
	                if (!tab.equals(currentTab)) {
	                    driver.switchTo().window(tab);
	                    break;
	                }
	            }

	            // Verify that you're on the correct page (optional)
	            System.out.println("Current Page Title: " + driver.getTitle());

	            // Wait for the "Successful" button and click it
	            WebElement successButton = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//button[@class='btn btnd' and @onclick='submitSuccess()']")));
	            
	            successButton.click();

	            System.out.println("Successfully clicked the button!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
}		 
			 
}
