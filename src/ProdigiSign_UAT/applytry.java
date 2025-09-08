package ProdigiSign_UAT;

	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;

	public class applytry {

	    public static void main(String[] args) throws InterruptedException {
	   
	    
	    	
	    		
	    	
	    				
	    		
	    		
	    		ChromeOptions options = new ChromeOptions(); // This is use chrome option like allow ,block ask me before allow 
	    	    options.addArguments("--use-fake-ui-for-media-stream"); // Automatically accept camera/mic permission pop-ups
	    	    options.addArguments("--disable-notifications"); // Disable any browser notifications
	    		
	    	 // Open the Cheacker Portal 
	    		
	    		WebDriver driver=new ChromeDriver(options);
	    		driver.manage().window().maximize(); // Max the Size of Screen 
	    		driver.get("https://uatnewmodeladmin.prodigisign.org/Authorization/Login?returnUrl=/");
	    		
	    		
	    		       // Enter the Email id 
	    				driver.findElement(By.id("uEmail")).sendKeys("vishwas.adagale@prodigisign.org ");
	    				
	    				// eKYC PIN
	    				driver.findElement(By.id("uPassword")).sendKeys("ATv1rbeOpPG8Tgx");
	    				
	    				//click sendOTP
	    				driver.findElement(By.id("loginbtn")).click();
	    				
	    				Thread.sleep(2000);
	    				
	    				
	    				// Locate and click the "Orders" menu to expand it
	    	            WebElement ordersMenu = driver.findElement(By.xpath("//p[normalize-space(text())='Orders']"));
	    	            ordersMenu.click();

	    				Thread.sleep(2000);

	    	            // Locate and click the "View Order Listing" link
	    	            WebElement viewOrderListing = driver.findElement(By.xpath("//a[@href='/Order/OrderListing']//p[text()='View Order Listing']"));
	    	            viewOrderListing.click();
	    	            
	    	            
	    	            Thread.sleep(2000);
	    	            
	    	            
	    	            // click the first PID in the list 
	    	            WebElement PIDLink =driver.findElement(By.xpath("(//table[@id='data_id']//a)[1]"));
	    	            PIDLink.click();
	    	    	    
	    	    	    
	    	          
	    	    	    // Take time to load the page  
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
	    	            
	    	            
	    	            Thread.sleep(2000);
	    	            
	    	            
	    	            
	    	      
	    	      	    
	    	              
	    	              
	    	              
	    	  		  //  Photo 
	    	  	        
	    	  		    	 //View Photo button click 
	    	              WebElement ViewPhotoButton = driver.findElement(By.name("viewApplicant Photo"));
	    	  		    	ViewPhotoButton.click();
	    	              
	    	              Thread.sleep(2000);
	    	              
	    	              
	    	            //Write Photo Remark  
	    	      	    driver.findElement(By.id("pRemark")).sendKeys("OK");
	    	      	    
	    	      	    
	    	      	    try {
	    	      	        WebElement finalElement = driver.findElement(By.id("exampleModalCenter"));
	    	      	        if (finalElement.isDisplayed()) {
	    	      	            js.executeScript("arguments[0].scrollIntoView(true);", finalElement);
	    	      	        } else {
	    	      	            System.out.println("Element is not visible on the page.");
	    	      	        }
	    	      	    } catch (Exception e) {
	    	      	        e.printStackTrace();
	    	      	    }
	    	      	    
	    	      	    
	    	      	  ////Click Photo Approve button  
	    	              WebElement ApprovePhotoButton=driver.findElement(By.xpath("//button[text()='Approve']"));
	    	              ApprovePhotoButton.click(); 
	    	           
	    	      	    
	    	      	    
	    	            //Click Photo Record button 
	    	      	    WebElement PhotoRecordButton=driver.findElement(By.xpath("//button[text()='OK']"));
	    	      	    PhotoRecordButton.click(); 
	    	           
	    	      	    
	    	      	    
	    	      	    
	    	      	    
	    	      	    
	    	      	    
	    	      	    
	    	      	   //IDproof 
	    	      	  //View IDproof button click 
	    	      	    WebElement ViewIDPrrof = driver.findElement(By.name("viewId Proof"));
	    	              ViewIDPrrof.click();
	    	              
	    	              Thread.sleep(2000);
	    	              
	    	              
	    	              //Scroll down
	    	              try {
	    	                  WebElement finalElement = driver.findElement(By.id("exampleModalCenter"));
	    	                  js.executeScript("arguments[0].scrollIntoView(true);", finalElement);
	    	              } catch (Exception e) {
	    	                  e.printStackTrace();
	    	              }
	    	              
	    	              Thread.sleep(2000);
	    	              
	    	              //Write IdProof Remark 
	    	      	    driver.findElement(By.id("pRemark")).sendKeys("OK");
	    	      	    
	    	      	    
	    	      	    //Click IdProof Approve button   
	    	      	    WebElement IdProofApproveButton=driver.findElement(By.id("btnApproveStuff"));
	    	      	    IdProofApproveButton.click();
	    	      	    
	    	      	    
	    	      	  
	    	      	    
	    	      	  //Click IdProof Record button 
	    	      	    WebElement IdProofRecordButton=driver.findElement(By.xpath("//button[text()='OK']"));;
	    	      	    IdProofRecordButton.click();
	    	      	    Thread.sleep(1000);       
	    	            
	    	    	    
	    	   // video
	    	         
	    	            
	    	            //View Video button click 
	    	            WebElement Viewvideo = driver.findElement(By.name("viewVideo"));
	    	            Viewvideo.click();
	    	              
	    	              Thread.sleep(1000);

	    	              //Play video button
	    	              WebElement VideoButtonStart =driver.findElement(By.id("myVideo"));
	    	              VideoButtonStart.click();
	    	              
	    	              Thread.sleep(12000); // wait for 11 sec
	    	              
	    	              // Pause video button 
	    	              WebElement VideoButtonPause =driver.findElement(By.id("myVideo"));
	    	              VideoButtonPause.click();
	    	              Thread.sleep(1000); 
	    	              
	    	              
	    	              //Write Video Remark 
	    	      	    driver.findElement(By.id("vRemark")).sendKeys("OK");
	    	      	    Thread.sleep(2000);
	    	      	    
	    	      	    
	    	      	    // Scroll down
	    	      	 // Locate the modal container
	    	      	  //  WebElement modal = driver.findElement(By.xpath("//div[@id='exampleModalVideo']"));

	    	      	    // Scroll the modal
	    	      	    //((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", modal);
	    	                Thread.sleep(2000);
	    	                driver.findElement(By.xpath("(//button[text()='Approve'])[2]")).click();
	    	                try {
	    	    	      		
	    		    	      	    
	    		    	      	    

	              	            // Perform actions to trigger the pop-up
	              	            // For example:
	    	    	      		driver.findElement(By.xpath("//button[text()='OK']")).click();

	              	            // Switch to the alert pop-up
	              	            Alert alert = driver.switchTo().alert();

	              	            // Print the alert message (for debugging purposes)
	              	            System.out.println("Alert Message: " + alert.getText());

	              	            // Click "OK" on the pop-up
	              	            alert.accept();

	              	            // Refresh the page
	              	            driver.navigate().refresh();

	              	            // Optional: Verify the page is reloaded
	              	            System.out.println("Page refreshed successfully!");

	              	        } catch (Exception e) {
	              	            e.printStackTrace();
	              	        } 
	    	                
	    	                
	    	               
	    	      	            
	    	      	            
	    	  		    	  
	    	  		    	    
	    	  		    	//Click Video Approve button  
	   	    	      	    // WebElement VideoApprovebutton  = driver.findElement(By.xpath("(//button[text()='Approve'])[2]"));
	   	    	      	   // VideoApprovebutton.click();  
	    	         
	    	   //ViewVideo
	    	    	    
	    	    	  //View Video button click 
	    		          WebElement ViewVideoRecord = driver.findElement(By.xpath("//button[text()='Record Video']"));
	    		          ViewVideoRecord.click();
	    		            
	    		            Thread.sleep(1000);

	    		            //Play video button
	    		            WebElement VideoRecordStart =driver.findElement(By.id("start"));
	    		            VideoRecordStart.click();
	    		            Thread.sleep(2000);
	    		            
	    		            
	    		            // Pause video button 
	    		            WebElement VideoRecordPause =driver.findElement(By.id("record"));
	    		            VideoRecordPause.click();
	    		            Thread.sleep(7000); // wait for 11 sec
	    		            
	    		            
	    		            WebElement Videosubmit =driver.findElement(By.id("download"));
	    		            Videosubmit.click();
	    		          
	    		    	    
	    		   
	    		            try {
	    	    	      		
    		    	      	    
    		    	      	    

	              	            // Perform actions to trigger the pop-up
	              	            // For example:
	    	    	      		driver.findElement((By.id("download"))).click();

	              	            // Switch to the alert pop-up
	              	            Alert alert = driver.switchTo().alert();

	              	            // Print the alert message (for debugging purposes)
	              	            System.out.println("Alert Message: " + alert.getText());

	              	            // Click "OK" on the pop-up
	              	            alert.accept();

	              	            // Refresh the page
	              	            driver.navigate().refresh();

	              	            // Optional: Verify the page is reloaded
	              	            System.out.println("Page refreshed successfully!");

	              	        } catch (Exception e) {
	              	            e.printStackTrace();
	              	        } 
	    	                
	    	              Thread.sleep(2000) ;
	    	               
	    	      	            
	    	      	            
	    		          
	    		                // Click on the approve button
	    		            	
	    		            	
	    		            	
	    		            	
	    		            	

	    		            	       

	    		                
	    			    	 	
	    		                
	    	 	  	  //Click Video done button 
	    	 		    	
	    	          
	    				
	    	 		    	 WebElement VideoDone=driver.findElement(By.xpath("//button[text()='Done']"));
	    	 		    	VideoDone.click();
	    	 		    
	    	 		   	driver.navigate().refresh();




   
		          
	    
	    }
	    }  