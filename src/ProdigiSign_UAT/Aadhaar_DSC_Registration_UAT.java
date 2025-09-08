package ProdigiSign_UAT;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;


public class Aadhaar_DSC_Registration_UAT {
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver=new ChromeDriver();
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
	    
	    // Select "eKYC Type" - PAN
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
	    addressProof.sendKeys("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\offlineaadhaar20241227063235361.zip");
	    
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
	    driver.findElement(By.id("pEkycPin")).sendKeys("123456");
	    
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
	    
	 //Screenshot of Preview Page
	    TakesScreenshot ts=(TakesScreenshot)driver;
		File dest=ts.getScreenshotAs(OutputType.FILE);
		File target=new File("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\Aadhaar_Preview_01.png");
		FileHandler.copy(dest,target);
		
		

		//Print eKYC ID on the Console
	    WebElement ekycElement=driver.findElement(By.xpath("//strong[contains(text(),'@mobile.prodigisign')]"));
		String ekycId=ekycElement.getText();
		System.out.println("eKYC ID: "+ekycId);
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		
		
		
		
		// Click on Agreement Checkbox
	    WebElement agreeBox = driver.findElement(By.id("chk_Terms"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", agreeBox);
		
		// Click on "Pay Later & Proceed"
	    WebElement payLater_Btn = driver.findElement(By.id("submitPayBtn"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", payLater_Btn);
	    
		Thread.sleep(7000);
		
		// Screenshot of PID
	    TakesScreenshot pid=(TakesScreenshot)driver;
		File dst=pid.getScreenshotAs(OutputType.FILE);
		File trgt=new File("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\Aadhaar_DSC_01.png");
		FileHandler.copy(dst,trgt);
		
		
		 
		
		
		  //Print PID on the Console
	    WebElement pidElement = driver.findElement(By.id("swal2-title"));
	    System.out.println(pidElement.getText());
	    
	}

	
}
