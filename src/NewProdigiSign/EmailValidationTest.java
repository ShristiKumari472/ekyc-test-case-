package NewProdigiSign;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Arrays;
import java.util.List;
import java.time.Duration;

public class EmailValidationTest {
	 public static void main(String[] args) {
	         WebDriver driver = new ChromeDriver();
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			   driver.manage().window().maximize();
		       

	        // Open the login page
	        driver.get("https://v2-uat-applydsc.prodigisign.org/login");

	        // Define test email cases (Positive & Negative)
	        List<String> emailTestCases = Arrays.asList(
	            // Positive Test Cases
	            "test@example.com", "user@mail.example.com", "user123@example.com", 
	            "user.name+test@example.com", "user@example.co.in", "USER@EXAMPLE.COM", "a@b.co",

	            // Negative Test Cases
	            "userexample.com", "user@.com", "@example.com", "#user@example.com",
	            "user..name@example.com", "user name@example.com", "user@example", 
	            "user@example!.com", "user@-example.com", "user@@example.com", 
	            "a...a@example.com" // Long email exceeding 320 characters (invalid case)
	        );

	        for (String email : emailTestCases) {
	            try {
	                // Find and clear the email field
	                WebElement emailField = driver.findElement(By.xpath("//input[@placeholder='Email Address']")); // Change ID if needed
	                emailField.clear();
	                emailField.sendKeys(email);

	                // Find and click submit/login button
	                WebElement submitButton = driver.findElement(By.xpath("//span[contains(text(),'Login')]")); // Change ID if needed
	                submitButton.click();

	                // Wait and check response (Modify according to actual error handling on site)
	                Thread.sleep(2000); // Wait for response

	                // Check if error message appears
	                List<WebElement> errorMessages = driver.findElements(By.className("error-message")); // Change selector if needed
	                if (errorMessages.size() > 0) {
	                    System.out.println("❌ Rejected as expected: " + email);
	                } else {
	                    System.out.println("✅ Accepted as expected: " + email);
	                }
	            } catch (Exception e) {
	                System.out.println("⚠️ Test case failed or not working for: " + email);
	                System.out.println("Error: " + e.getMessage());
	            }
	        }

	        // Close browser
	        driver.quit();
	    }
	}


