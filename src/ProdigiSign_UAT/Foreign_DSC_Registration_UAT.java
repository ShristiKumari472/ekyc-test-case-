package ProdigiSign_UAT;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;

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

public class Foreign_DSC_Registration_UAT {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		//Initialize Driver
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://uatapply.prodigisign.org/");

// Home-page
		
		//Click on Buy DSC
		WebElement buyDsc=driver.findElement(By.xpath("//a[contains(text(),'Buy DSC')]"));
		buyDsc.click();

		
// Dashboard Page
		
		// Select "User Type" - Foreign Individual
	    WebElement userTypeDropdown = driver.findElement(By.id("KycTypeList"));
	    Select selectUserType = new Select(userTypeDropdown);
	    selectUserType.selectByVisibleText("Foreign Individual");
	    
	    Thread.sleep(500);

	    // Select "Certificate Type" - Signing
	    WebElement certificateTypeDropdown = driver.findElement(By.id("certiTypeList"));
	    Select selectCertificateType = new Select(certificateTypeDropdown);
	    selectCertificateType.selectByVisibleText("Signing");

	    Thread.sleep(500);
	    
	    // Select "Validity" - 1 year
	    WebElement validityDropdown = driver.findElement(By.id("validityList"));
	    Select selectValidity = new Select(validityDropdown);
	    selectValidity.selectByVisibleText("3 Years");

	    Thread.sleep(500);
	    
	    // Select "Token Type" - Crypto Token
	    WebElement tokenTypeDropdown = driver.findElement(By.id("TokenType"));
	    Select selectTokenType = new Select(tokenTypeDropdown);
	    selectTokenType.selectByVisibleText("Crypto Token");

	    Thread.sleep(500);
	    
	    // Select "Assisted Service" - Required
	    WebElement assistedServiceDropdown = driver.findElement(By.id("AssistedServiceList"));
	    Select selectAssistedService = new Select(assistedServiceDropdown);
	    selectAssistedService.selectByVisibleText("Required");
	    
	    Thread.sleep(1000);
	    
	    // Click "Proceed" button
	    WebElement proceedButton = driver.findElement(By.id("submitBtn"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", proceedButton);
	    
	    
// Email ID Verification page
	    
	    // Enter Email ID
	    driver.findElement(By.id("uMobileNo")).sendKeys("deepmala.das@rannlab.com");
	    
	    // Click "Get OTP" button
	    WebElement getEmailOTP=driver.findElement(By.id("sendOtp"));
	    getEmailOTP.click();
	    
	    Thread.sleep(2000);
	    
	    // Enter Email OTP
	    driver.findElement(By.id("uOTP")).sendKeys("123456");
	   
	    Thread.sleep(2000);
	    
	    // Click on "OK" button of popup
	    WebElement emailOK_Btn=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	    emailOK_Btn.click();
		
	    Thread.sleep(2000);
	    
	    // Click "Verify" button
	    WebElement emailVerify=driver.findElement(By.id("VerifyBtn"));
	    emailVerify.click();
	    
	    // Click "Create New Application" button
	    WebElement newApplication_Btn=driver.findElement(By.id("BuyDscBtn"));
	    newApplication_Btn.click();
	    
	    
// Foreign DSC Registration page
	    
	    //Passport Checkbox
	    WebElement psprtBox = driver.findElement(By.id("isPassportNo"));
       ((JavascriptExecutor)driver).executeScript("arguments[0].click();", psprtBox);
		   
		   Thread.sleep(3000);
		   
		   
	    // Enter "Name as per PAN"
	    driver.findElement(By.id("pName")).sendKeys("Cristiano");
	    
	    // Select Gender
	    WebElement genderDropdown = driver.findElement(By.id("genderDropdown"));
	    Select gender = new Select(genderDropdown);
	    gender.selectByVisibleText("Male");
	    
	    // Select Date of Birth
	    WebElement dob=driver.findElement(By.xpath("//input[@id='pDateOfBirth']"));
	    dob.clear();
	    dob.sendKeys("31-07-1969");
	   
	    
	    Thread.sleep(3000);
	    
	    // Enter PAN No
	   //driver.findElement(By.id("pPanNumber")).sendKeys("ASYPS3835R"+Keys.ENTER);
	    
	   driver.findElement(By.id("passportNo")).sendKeys("CR070707"+Keys.ENTER);
	    
	    Thread.sleep(3000);
	    
	    // Click on "OK" button of popup
	//    WebElement popupOK=driver.findElement(By.xpath("//button[contains(text(),'OK')]"));
	//    popupOK.click();
	    
	    // Enter eKYC PIN
	    driver.findElement(By.id("pEkycPin")).sendKeys("123456");
	    
	    // Enter the Address
	    driver.findElement(By.id("pAddress")).sendKeys("619, Didi apartment, Tanjore, Andaman & Nicobar Islands");
	    
	    // Enter the Pincode
	    driver.findElement(By.id("pPincode")).sendKeys("S2000"+Keys.ENTER);
	    Thread.sleep(3000);
	    
	    // Enter the City
	    driver.findElement(By.id("pCity")).sendKeys("Barcelona"+Keys.ENTER);
	    
	    // Enter the State
//      driver.findElement(By.id("pState")).sendKeys("Barca");
	    Thread.sleep(3000);
	    // Select Country
	    WebElement countryDropdown = driver.findElement(By.id("aCountryName"));
	    countryDropdown.click();

	    // Use XPath to find the option by its text
	    WebElement countryOption = driver.findElement(By.xpath("//select[@id='aCountryName']/option[text()='Spain']"));
	    countryOption.click();

	    // Enter BP Code (Default - "Yes")
	   // driver.findElement(By.id("referenceCode")).sendKeys("PRO59102");
	    
	    // Select No for BP Code 
	   WebElement noBP=driver.findElement(By.xpath("//input[@id='no']"));
	    noBP.click();
	    
	    Thread.sleep(1000);
	    
	    // Upload Address proof
	    WebElement addressProof = driver.findElement(By.xpath("//input[@name='AddressProofFile']"));
	    addressProof.sendKeys("C:\\Users\\shris\\Downloads\\PNG photo 1.png");
	    
	    Thread.sleep(500);
	    
	    // upload ID Proof
	    WebElement idProof = driver.findElement(By.xpath("//input[@name='IdProofFile']"));
	    idProof.sendKeys("C:\\Users\\shris\\Downloads\\Prodigisign Doc.pdf");
	    
	    Thread.sleep(500);
	    
	    // Upload Photo
	    WebElement photo = driver.findElement(By.xpath("//input[@name='ApplicantPhotoFile']"));
	    photo.sendKeys("C:\\Users\\shris\\Downloads\\Iniesta (1).jpg");
	    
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
		File target=new File("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\Foreign_Preview_01.png");
		FileHandler.copy(dest,target);
		

		//Print eKYC ID on the Console
	    WebElement ekycElement=driver.findElement(By.xpath("//strong[contains(text(),'@foreign.prodigisign')]"));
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
	    TakesScreenshot pid=(TakesScreenshot)driver;
		File dst=pid.getScreenshotAs(OutputType.FILE);
		File trgt=new File("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\Foreign_DSC_01.png");
		FileHandler.copy(dst,trgt);
		
		  //Print PID on the Console
	    WebElement pidElement = driver.findElement(By.id("swal2-title"));
	    System.out.println(pidElement.getText());
	}

}
