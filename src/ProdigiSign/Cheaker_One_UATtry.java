package ProdigiSign;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Cheaker_One_UATtry {

	 public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://uatnewmodeladmin.prodigisign.org/Authorization/Login?returnUrl=/");

	        // Login
	        driver.findElement(By.id("uEmail")).sendKeys("sujay.tiwari@prodigisign.org");
	        driver.findElement(By.id("uPassword")).sendKeys("mrz2C9lduQEiJSr");
	        driver.findElement(By.id("loginbtn")).click();
	        Thread.sleep(2000);

	        // Navigate to Orders
	        driver.findElement(By.xpath("//p[normalize-space(text())='Orders']")).click();
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//a[@href='/Order/OrderListing']//p[text()='View Order Listing']")).click();
	        Thread.sleep(2000);

	        // Click first PID
	        driver.findElement(By.xpath("(//table[@id='data_id']//a)[1]")).click();
	        Thread.sleep(2000);

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	        Thread.sleep(2000);

	        // Process Approval Workflow
	        if (approveVideo(driver, js)) {
	            if (approvePhoto(driver, js)) {
	                approveIDProof(driver, js);
	            }
	        }

	        System.out.println("CheckerOne process completed.");
	        
	    }

	    private static boolean approveVideo(WebDriver driver, JavascriptExecutor js) throws InterruptedException {
	        try {
	            driver.findElement(By.name("viewVideo")).click();
	            Thread.sleep(1000);
	            WebElement video = driver.findElement(By.id("myVideo"));
	            video.click();
	            Thread.sleep(12000);
	            video.click(); // Pause
	            driver.findElement(By.id("vRemark")).sendKeys("OK");
	            scrollToElement(driver, js, "exampleModalVideo");
	            driver.findElement(By.xpath("(//button[text()='Approve'])[2]")).click();
	            driver.findElement(By.xpath("//button[text()='OK']")).click();
	            return true;
	        } catch (Exception e) {
	            System.out.println("Video approval skipped: " + e.getMessage());
	            return false;
	        }
	    }

	    private static boolean approvePhoto(WebDriver driver, JavascriptExecutor js) throws InterruptedException {
	        try {
	            driver.findElement(By.name("viewApplicant Photo")).click();
	            Thread.sleep(2000);
	            driver.findElement(By.id("pRemark")).sendKeys("OK");
	            scrollToElement(driver, js, "exampleModalCenter");
	            driver.findElement(By.xpath("//button[text()='Approve']")).click();
	            driver.findElement(By.xpath("//button[text()='OK']")).click();
	            return true;
	        } catch (Exception e) {
	            System.out.println("Photo approval skipped: " + e.getMessage());
	            return false;
	        }
	    }

	    private static void approveIDProof(WebDriver driver, JavascriptExecutor js) throws InterruptedException {
	        try {
	            driver.findElement(By.name("viewId Proof")).click();
	            Thread.sleep(2000);
	            scrollToElement(driver, js, "exampleModalCenter");
	            driver.findElement(By.id("pRemark")).sendKeys("OK");
	            driver.findElement(By.id("btnApproveStuff")).click();
	            driver.findElement(By.xpath("//button[text()='OK']")).click();
	        } catch (Exception e) {
	            System.out.println("ID Proof approval skipped: " + e.getMessage());
	        }
	    }

	    private static void scrollToElement(WebDriver driver, JavascriptExecutor js, String elementId) {
	        WebElement element = driver.findElement(By.id(elementId));
	        js.executeScript("arguments[0].scrollIntoView(true);", element);
	    }
	}
