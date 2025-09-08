package ProdigiSign_UAT;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Aadhaar_DSC_Registration_UAT_1 {
	
	
	public static void main(String[] args) throws InterruptedException, IOException, AWTException {
		 
        // Create ChromeOptions and configure permissions
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--use-fake-ui-for-media-stream"); // Automatically allow camera/microphone access
 
        // Initialize WebDriver with ChromeOptions
        WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://uatapply.prodigisign.org/");

// Home-page
		
		//Click on Buy DSC
		WebElement buyDsc=driver.findElement(By.xpath("//a[contains(text(),'Buy DSC')]"));
		buyDsc.click();

		
// Dashboard Page
		
		// Select "User Type" - e.g., Individual
	    WebElement userTypeDropdown = driver.findElement(By.id("KycTypeList"));
	    Select selectUserType = new Select(userTypeDropdown);
	    selectUserType.selectByVisibleText("Individual");
	    
	    Thread.sleep(500);

	    // Select "Certificate Type" - Encryption
	    WebElement certificateTypeDropdown = driver.findElement(By.id("certiTypeList"));
	    Select selectCertificateType = new Select(certificateTypeDropdown);
	    selectCertificateType.selectByVisibleText("Encryption");

	    Thread.sleep(500);
	    
	    // Select "Validity" - e.g., 2 years
	    WebElement validityDropdown = driver.findElement(By.id("validityList"));
	    Select selectValidity = new Select(validityDropdown);
	    selectValidity.selectByVisibleText("2 Years");

	    Thread.sleep(500);
	    
	    // Select "Token Type" - e.g., Crypto Token
	    WebElement tokenTypeDropdown = driver.findElement(By.id("TokenType"));
	    Select selectTokenType = new Select(tokenTypeDropdown);
	    selectTokenType.selectByVisibleText("Crypto Token");

	    Thread.sleep(500);
	    
	    // Select "Assisted Service" - e.g., Required
	    WebElement assistedServiceDropdown = driver.findElement(By.id("AssistedServiceList"));
	    Select selectAssistedService = new Select(assistedServiceDropdown);
	    selectAssistedService.selectByVisibleText("Required");
	    
	    Thread.sleep(500);
	    
	    // Select "eKYC Type" - Aadhaar
	    WebElement eKYCtype=driver.findElement(By.id("AadharRadiobtn"));
	    eKYCtype.click();

	    Thread.sleep(1000);
	    
	    // Click "Proceed" button
	    WebElement proceedButton = driver.findElement(By.id("submitBtn"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", proceedButton);
	    
	    
// Mobile Verification page
	    
	    // Enter Aadhaar registered Mobile No
	    driver.findElement(By.id("uMobileNo")).sendKeys("7045774033");
	    
	    // Click "Get OTP" button
	    WebElement getMobileOTP=driver.findElement(By.id("sendOtp"));
	    getMobileOTP.click();
	    
	    Thread.sleep(2000);
	    
	    // Enter Mobile OTP
	    driver.findElement(By.id("uOTP")).sendKeys("123456");
	   
	    Thread.sleep(2000);
	    
	    // Click on "OK" button of popup
	    WebElement mobileOK_Btn=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	    mobileOK_Btn.click();
		
	    Thread.sleep(2000);
	    
	    // Click "Verify" button
	    WebElement mobileVerify=driver.findElement(By.id("VerifyBtn"));
	    mobileVerify.click();
	    
	    // Click "Create New Application" button
	    WebElement newApplication_Btn=driver.findElement(By.id("BuyDscBtn"));
	    newApplication_Btn.click();
	
	    
// Aadhaar XML upload page
	    
	    // Click on Aadhaar Offline button
	    WebElement offlineAadhaar=driver.findElement(By.xpath("//button[contains(text(),'Aadhaar Offline')]"));
	    offlineAadhaar.click();
	    
	    // Upload Aadhaar XML file
	    WebElement addressProof = driver.findElement(By.xpath("//input[@name='FileName']"));
	    addressProof.sendKeys("C:\\Users\\shris\\Downloads\\offlineaadhaar20241227063235361.zip");
	    
	    Thread.sleep(500);
	    
	    // Enter Share Code
	    driver.findElement(By.id("ShareCode")).sendKeys("1234");
	    
	    // Click on Agreement Checkbox
	    WebElement agreeXml = driver.findElement(By.id("chk_Terms"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", agreeXml);
	    
	    // Click on Proceed Button
	    WebElement prcdBtn=driver.findElement(By.id("registerBtn"));
	    prcdBtn.click();
	    
	    
// Aadhaar DSC Registration page

       // Click on Name as per PAN checkbox (Optional)
	    WebElement namePAN = driver.findElement(By.id("chk_Terms1"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", namePAN);
	    
	   // Upload PAN (Optional)
	    WebElement idProof = driver.findElement(By.xpath("//input[@name='IdProofFile']"));
	    idProof.sendKeys("C:\\Users\\shris\\Downloads\\Prodigisign Doc.pdf");
	    
	    // Enter PAN No
	    driver.findElement(By.id("pPanNumber")).sendKeys("CHNPD2893L");
	    
	    // Enter Name as per PAN
	    driver.findElement(By.id("Name")).sendKeys("Deepmala Das");
	    
	    // Enter Date of Birth
	    WebElement dob=driver.findElement(By.xpath("//input[@id='DateOfBirth']"));
	    dob.clear();
	    dob.sendKeys("26-05-1992");
	    
	    Thread.sleep(2000);
	    
	    // Click on "Verify" button to verify PAN
	    WebElement verifyPan=driver.findElement(By.id("VerifyPanBtn"));
	    verifyPan.click();
	    
	    Thread.sleep(3000);
	    
	    // Enter Email ID
	    driver.findElement(By.id("pEmail")).sendKeys("arvind@rannlab.com"+Keys.ENTER);
	    
	    Thread.sleep(1000);
	    
	    // Click on "Send OTP" button
	    WebElement sendOTP=driver.findElement(By.xpath("//a[contains(text(),'Send OTP')]"));
	    sendOTP.click();
	    
	    // Click on "OK" button of popup
	    WebElement emailOK_Btn=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	    emailOK_Btn.click();
	    
	    // Click on "Verify" button
	    WebElement verify_Btn=driver.findElement(By.xpath("//a[contains(text(),'Verify')]"));
	    verify_Btn.click();
	    
	    // Enter Email OTP
	    driver.findElement(By.id("otpInput")).sendKeys("123456");
	    
	    // Click on "OK" button to verify Email ID
	    WebElement verifyOK_Btn=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	    verifyOK_Btn.click();
	    
	    Thread.sleep(1000);
	    
	    // Click on "OK" button of Email verified popup
	    WebElement verifiedOK_Btn=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	    verifiedOK_Btn.click();
	    
	    // Enter eKYC PIN
	    WebElement ekycPin= driver.findElement(By.id("pEkycPin"));
	    ekycPin.sendKeys("123456");
	    
	    // Enter BP Code (Default - "Yes")
	 // driver.findElement(By.id("referenceCode")).sendKeys("PRO59102");
	    
	    // Select No for BP Code
	    WebElement noBP = driver.findElement(By.xpath("//input[@id='no']"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", noBP);
	    
	    Thread.sleep(1000);
	    
	    // Enter Remarks
	    driver.findElement(By.id("aRemark")).sendKeys("PID generated by Automation");
	    
	    // Click on "Proceed" button
	    WebElement proceedNext = driver.findElement(By.id("registerBtn"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", proceedNext);
	    
	    Thread.sleep(7000);
	    
	    
//Preview Page 
	    
	 // Screenshot of Preview Page
	    TakesScreenshot ts=(TakesScreenshot)driver;
		File dest=ts.getScreenshotAs(OutputType.FILE);
		File target=new File("C:\\Users\\shris\\eclipse-workspace\\Selenium4Practice\\Screenshots\\Aadhaar_Preview_01.png");
		FileHandler.copy(dest,target);
		

		//Print eKYC ID on the Console
	    WebElement ekycElement=driver.findElement(By.xpath("//strong[contains(text(),'@mobile.prodigisign')]"));
		String ekycId=ekycElement.getText();
		System.out.println("eKYC ID: "+ekycId);
		
		// Click on Agreement Checkbox
	    WebElement agreeBox = driver.findElement(By.id("chk_Terms"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", agreeBox);
		
		// Click on "Pay Later & Proceed"
	    WebElement payLater_Btn = driver.findElement(By.id("submitPayBtn"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", payLater_Btn);
	    
		Thread.sleep(7000);
		
		// Screenshot of PID
	    TakesScreenshot pidPopup=(TakesScreenshot)driver;
		File dst=pidPopup.getScreenshotAs(OutputType.FILE);
		File trgt=new File("C:\\Users\\shris\\eclipse-workspace\\Selenium4Practice\\Screenshots\\Aadhaar_DSC_01.png");
		FileHandler.copy(dst,trgt);
		
		// Print PID on the Console
	    WebElement pidElement = driver.findElement(By.id("swal2-title"));
	    String successMsg = pidElement.getText();
	    String[] words = successMsg.split(" ");
	    String pid = words[words.length-1];
	    System.out.println("PID: "+pid);
	    
	    // Clicking on OK button on PID popup
	    WebElement pidOk= driver.findElement(By.xpath("//button[text()='OK']"));
	    pidOk.click();

	   
// ProdigiSign Homepage
	    
	    // Enter eKYC ID
	    driver.findElement(By.id("uKycId")).sendKeys(ekycId);
	    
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
	    
	    Thread.sleep(5000);

	    
// eKYC Order List page
	    
	    // Click on Video button of the first PID on Order List
	    WebElement video=driver.findElement(By.xpath("(//a[text()='Video'])[1]"));
	    video.click();
	    
	    Thread.sleep(3000);
	    
	    
// Record Video page
	    
	    // Click on Start Camera button
	    WebElement startCam=driver.findElement(By.id("start"));
	    startCam.click();
	    
        Thread.sleep(3000);
	    
	    // Click on Start Recording button
        WebElement startRecord = driver.findElement(By.id("record"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", startRecord);
	    
	    // Wait for 25 seconds to record the video
	    Thread.sleep(30000);
	    
	    // Click on Submit button
	    WebElement submit = driver.findElement(By.xpath("//button[text()='Submit']"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", submit);
	    
	    Thread.sleep(30000);
	    
	    // Click on Done button of Video recorded success popup
	    WebElement done = driver.findElement(By.xpath("//button[text()='Done']"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", done);
	    
	    System.out.println("Video Recorded Successfully!");
	    
	    // Click on Go to Order List button
	    WebElement orderList=driver.findElement(By.xpath("//a[text()='Go to Order List']"));
	    orderList.click();
	    
	
	    
// Open Checker Portal
	    
	    WebDriver driver2=driver.switchTo().newWindow(WindowType.TAB); 
		driver2.get("https://uatnewmodeladmin.prodigisign.org/Authorization/Login?returnUrl=/");
	    
		// Enter a random CheckerOne Email ID
	    driver2.findElement(By.id("uEmail")).sendKeys("sujay.tiwari@prodigisign.org");
	    
	    // Enter a random CheckerOne Email ID
	    driver2.findElement(By.id("uPassword")).sendKeys("mrz2C9lduQEiJSr");
	    
	    // Click on Login button
	    driver2.findElement(By.id("loginbtn")).click();
	    
	    Thread.sleep(3000);
	    
	    // Click on Track DSC button
	    WebElement trackDsc0=driver.findElement(By.xpath("//a[normalize-space()='Track DSC']"));
	    trackDsc0.click();

	    // Enter the PID
	    WebElement trackPid= driver2.findElement(By.id("pPID"));
	    trackPid.sendKeys(pid);
	    
	    // Click on Track DSC Status button
	    driver2.findElement(By.id("registerBtn")).click();
	    
	    Thread.sleep(7000);
	    
	    // Print the assigned name of CheckerOne
	    WebElement cOneAssign=driver.findElement(By.id("lblDSCAssign"));
		String checkerOne=cOneAssign.getText();
		System.out.println("Checker One: "+checkerOne);
		
		// Click on Logout button
		driver2.findElement(By.id("logOutBtn")).click();

// Log into the Assigned Checker One
		
		if(checkerOne.trim().equalsIgnoreCase("deepmala deepmala"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("deepmala.das@rannlab.com");
		    driver2.findElement(By.id("uPassword")).sendKeys("ProdigiSign");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else if(checkerOne.trim().equalsIgnoreCase("Sujay Tiwari"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("sujay.tiwari@prodigisign.org");
		    driver2.findElement(By.id("uPassword")).sendKeys("mrz2C9lduQEiJSr");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else if(checkerOne.trim().equalsIgnoreCase("Kiran Jadhav"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("kiran.jadhav@prodigisign.org");
		    driver2.findElement(By.id("uPassword")).sendKeys("5LH6deeJ4rQ1Hnf");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else if(checkerOne.trim().equalsIgnoreCase("Santosh Dalavi"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("santosh.dalavi@prodigisign.org");
		    driver2.findElement(By.id("uPassword")).sendKeys("Rs169iH9rlZZMz6");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else 
		{
			driver2.findElement(By.id("uEmail")).sendKeys("amol.adagale@prodigisign.org");
			driver2.findElement(By.id("uPassword")).sendKeys("Plq8Rpn06QadLpG");
			driver2.findElement(By.id("loginbtn")).click();
		}
		
		Thread.sleep(1000);
		
		// Click on Orders button on Side Menu
        driver2.findElement(By.xpath("//p[normalize-space()='Orders']")).click();
        
        // Click on View Order Listing button
        driver2.findElement(By.xpath("//p[text()='View Order Listing']")).click();
        
        Thread.sleep(1000);
        
        // Locate and click on same PID from the table
        WebElement samePid1 = driver.findElement(By.xpath("//td//a[text()='"+pid+"']"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", samePid1);
        
        Thread.sleep(7000);
        
        JavascriptExecutor js1=(JavascriptExecutor)driver2;
        js1.executeScript("window.scrollTo(0,document.body.scrollHeight);");
        
        Thread.sleep(1000);
        
        // Approve ID Proof
        driver2.findElement(By.name("viewId Proof")).click();
        Thread.sleep(1000);
        driver2.findElement(By.id("pRemark")).sendKeys("Okay");
        driver2.findElement(By.id("btnApproveStuff")).click();
        Thread.sleep(3000);
        driver2.findElement(By.xpath("//button[text()='OK']")).click();
        Thread.sleep(1000);
        
        // Approve Applicant Photo
        driver2.findElement(By.name("viewApplicant Photo")).click();
        Thread.sleep(1000);
        driver2.findElement(By.id("pRemark")).sendKeys("Okay");
        driver2.findElement(By.id("btnApproveStuff")).click();
        Thread.sleep(5000);
        driver2.findElement(By.xpath("//button[text()='OK']")).click();
        Thread.sleep(1000);
        
        // Approve Video
        driver2.findElement(By.name("viewVideo")).click();
        Thread.sleep(3000);
        driver2.findElement(By.id("myVideo")).click();
        Thread.sleep(12000);
        driver2.findElement(By.id("myVideo")).click();
        Thread.sleep(3000);
        driver2.findElement(By.id("vRemark")).sendKeys("Okay");
        Thread.sleep(5000);
        driver2.findElement(By.xpath("(//button[text()='Approve'])[2]")).click();
        Thread.sleep(5000);
        try {
            // Click on the approve button
    driver.findElement(By.id("approveButton")).click();
            
            // Wait to see if an alert appears
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            if (wait.until(ExpectedConditions.alertIsPresent()) != null) {
                // Handle the alert
                Alert alert = driver.switchTo().alert();
                //System.out.println("Alert text: " + alert.getText()); // Optional: log alert text
                alert.accept(); // Click OK on the alert
            } else {
                //System.out.println("No alert appeared.");
            }
        } catch (WebDriverException e) {
          //  System.out.println("Error occurred: " + e.getMessage());
        }
        
//		try {
//        WebElement ok=driver2.findElement(By.xpath("//button[text()='OK']"));
//        ok.click();
//		}catch(NoSuchElementException e) {
//			
//		}
        Thread.sleep(1000);
        
        JavascriptExecutor js2=(JavascriptExecutor)driver2;
        js2.executeScript("window.scrollTo(0,0);");
        
        // Print the Status after CheckerOne Approval
        WebElement c1approve=driver.findElement(By.xpath("//strong[text()='SendToCheckerTwo']"));
		String c1status=c1approve.getText();
		System.out.println("Status: "+c1status);
		
		// Click on Home button on Side Menu
		driver2.findElement(By.xpath("//p[normalize-space()='Home']")).click();
		
		Thread.sleep(5000);
		
		  // Click on Track DSC button
	    WebElement trackDsc1=driver.findElement(By.xpath("//a[normalize-space()='Track DSC']"));
	    trackDsc1.click();

	    // Enter the PID
	    WebElement trackPid1= driver2.findElement(By.id("pPID"));
	    trackPid1.sendKeys(pid);
		
		 // Click on Track DSC Status button
	    driver2.findElement(By.id("registerBtn")).click();
	    
	    Thread.sleep(7000);
	    
	    // Print the assigned name of CheckerTwo
	    WebElement cTwoAssign=driver.findElement(By.id("lblDSCAssign"));
		String checkerTwo=cTwoAssign.getText();
		System.out.println("Checker Two: "+checkerTwo);
		
		Thread.sleep(3000);
		
		// Click on Logout button
		driver2.findElement(By.id("logOutBtn")).click();

// Log into the Assigned Checker Two
		
		if(checkerTwo.trim().equalsIgnoreCase("aravind aravind"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("aravindsa20@gmail.com");
		    driver2.findElement(By.id("uPassword")).sendKeys("Prodigi@zZm4yg ");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else if(checkerTwo.trim().equalsIgnoreCase("Om Shende"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("om.shende@prodigisign.org");
		    driver2.findElement(By.id("uPassword")).sendKeys("ZKsV5EgcGSA9yPj");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else if(checkerTwo.trim().equalsIgnoreCase("Vishwas Adagale"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("vishwas.adagale@prodigisign.org ");
		    driver2.findElement(By.id("uPassword")).sendKeys("ATv1rbeOpPG8Tgx");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else if(checkerTwo.trim().equalsIgnoreCase("Mrunal Khandagale"))
		{
		    driver2.findElement(By.id("uEmail")).sendKeys("mrunal.khandagale@prodigisign.org");
		    driver2.findElement(By.id("uPassword")).sendKeys("Zt7UOJNYW1e66RV");
		    driver2.findElement(By.id("loginbtn")).click();
		}
		else 
		{
			driver2.findElement(By.id("uEmail")).sendKeys("tanishka.bhalerao@prodigisign.org");
			driver2.findElement(By.id("uPassword")).sendKeys("bIGoSG7aM5vsgmB");
			driver2.findElement(By.id("loginbtn")).click();
		}
		
		Thread.sleep(1000);
		
		// Click on Orders button on Side Menu
        driver2.findElement(By.xpath("//p[normalize-space()='Orders']")).click();
        
        // Click on View Order Listing button
        driver2.findElement(By.xpath("//p[text()='View Order Listing']")).click();
        
        Thread.sleep(1000);
        
        // Locate and click on same PID from the table
        WebElement samePid2 = driver.findElement(By.xpath("//td//a[text()='"+pid+"']"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", samePid2);
        
        Thread.sleep(7000);
        
        JavascriptExecutor js3=(JavascriptExecutor)driver2;
        js3.executeScript("window.scrollTo(0,document.body.scrollHeight);");
        
        Thread.sleep(1000);
        
        // Approve ID Proof
        driver2.findElement(By.name("viewId Proof")).click();
        Thread.sleep(1000);
        driver2.findElement(By.id("pRemark")).sendKeys("Okay");
        driver2.findElement(By.id("btnApproveStuff")).click();
        Thread.sleep(3000);
        driver2.findElement(By.xpath("//button[text()='OK']")).click();
        Thread.sleep(1000);
        
        // Approve Applicant Photo
        driver2.findElement(By.name("viewApplicant Photo")).click();
        Thread.sleep(1000);
        driver2.findElement(By.id("pRemark")).sendKeys("Okay");
        driver2.findElement(By.id("btnApproveStuff")).click();
        Thread.sleep(5000);
        driver2.findElement(By.xpath("//button[text()='OK']")).click();
        Thread.sleep(1000);
        
        // Approve Video
        driver2.findElement(By.name("viewVideo")).click();
        Thread.sleep(3000);
        driver2.findElement(By.id("myVideo")).click();
        Thread.sleep(11000);
        driver2.findElement(By.id("myVideo")).click();
        driver2.findElement(By.id("vRemark")).sendKeys("Okay");
        Thread.sleep(1000);
        driver2.findElement(By.xpath("(//button[text()='Approve'])[2]")).click();
        Thread.sleep(3000);
        
        try {
            // Click on the approve button
    driver.findElement(By.id("approveButton")).click();
            
            // Wait to see if an alert appears
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            if (wait.until(ExpectedConditions.alertIsPresent()) != null) {
                // Handle the alert
                Alert alert = driver.switchTo().alert();
              //  System.out.println("Alert text: " + alert.getText()); // Optional: log alert text
                alert.accept(); // Click OK on the alert
            } else {
              //  System.out.println("No alert appeared.");
            }
        } catch (WebDriverException e) {
          //  System.out.println("Error occurred: " + e.getMessage());
        }
        
        driver2.findElement(By.xpath("//button[text()='OK']")).click();
        Thread.sleep(1000);
        
  // Record Video of CheckerTwo
        driver2.findElement(By.xpath("//button[text()='Record Video']")).click();
        
       // Click on Start Camera button
	    WebElement startCam1=driver.findElement(By.id("start"));
	    startCam1.click();
        Thread.sleep(3000);
	    
	    // Click on Start Recording button
        WebElement startRecord1 = driver.findElement(By.id("record"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", startRecord1);
	    
	    // Wait for 6 seconds to record the video
	    Thread.sleep(8000);
	    
	    // Click on Submit button
	    WebElement submit1 = driver.findElement(By.xpath("//button[text()='Submit']"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", submit1);
	    
	    Thread.sleep(35000);
        
        // Print the Status after CheckerTwo Approval
        WebElement c2approve=driver.findElement(By.xpath("//strong[text()='Approved']"));
		String c2status=c2approve.getText();
		System.out.println("Status: "+c2status);
		
// Switch back to ProdigiSIgn Apply Portal
		
		ArrayList<String> windowhandles=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowhandles.get(0));
		driver.navigate().refresh();
		
		Thread.sleep(2000);
		
		// Click on Complete eSign button
		driver.findElement(By.xpath("(//button[text()='Complete eSign'])[1]")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.id("esignForall")).click();
		
		Thread.sleep(15000);
		
		driver.findElement(By.xpath("//button[text()='OK']")).click();

	
	}
}
