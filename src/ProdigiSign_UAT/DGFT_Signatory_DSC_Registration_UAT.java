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

public class DGFT_Signatory_DSC_Registration_UAT {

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
		
		// Select "User Type" - Organization
	    WebElement userTypeDropdown = driver.findElement(By.id("KycTypeList"));
	    Select selectUserType = new Select(userTypeDropdown);
	    selectUserType.selectByVisibleText("Organization");
	    
	    Thread.sleep(1000);
	    
	    // Select Authorized Signatory
	    WebElement selectSignatory=driver.findElement(By.id("asIdbtn"));
	    selectSignatory.click();
	    
	    Thread.sleep(1000);

	    // Select "Certificate Type" - DGFT
	    WebElement certificateTypeDropdown = driver.findElement(By.id("certiTypeList"));
	    Select selectCertificateType = new Select(certificateTypeDropdown);
	    selectCertificateType.selectByVisibleText("DGFT");

	    Thread.sleep(500);
	    
	    // Select "Validity" - 3 years
	    WebElement validityDropdown = driver.findElement(By.id("validityList"));
	    Select selectValidity = new Select(validityDropdown);
	    selectValidity.selectByVisibleText("2 Years");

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
	    
	    Thread.sleep(500);
	    
	    // Enter DSC Quantity
	    WebElement dscQty=driver.findElement(By.id("pDscQuantity"));
	    dscQty.clear();
	    dscQty.sendKeys("2"+Keys.ENTER);

	    Thread.sleep(3000);
	    
	    // Click "Proceed" button
	    WebElement proceedButton = driver.findElement(By.id("submitBtn"));
	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", proceedButton);
	    
	    
// Mobile Verification page
	    
	    // Enter Mobile No
	    driver.findElement(By.id("uMobileNo")).sendKeys("7045774033");
	    
	    // Click "Get OTP" button
	    WebElement getMobileOTP=driver.findElement(By.id("sendOtp"));
	    getMobileOTP.click();
	    
	    Thread.sleep(5000);
	    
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
	    
	    
// DGFT Signatory DSC Registration page

	    // Enter "Name as per PAN"
	    driver.findElement(By.id("pName")).sendKeys("Aravind Senthilvel");
	    
	    // Select Gender
	    WebElement genderDropdown = driver.findElement(By.id("genderDropdown"));
	    Select gender = new Select(genderDropdown);
	    gender.selectByVisibleText("Male");
	    
	    // Select Date of Birth
	    WebElement dob=driver.findElement(By.xpath("//input[@id='pDateOfBirth']"));
	    dob.clear();
	    dob.sendKeys("20-08-1996"+Keys.ENTER);
	    
	    Thread.sleep(1000);
	    
	    // Enter PAN No
	    driver.findElement(By.id("pPanNumber")).sendKeys("CTDPA4833P"+Keys.ENTER);
	    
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
	    
        // Enter IEC Code
	    driver.findElement(By.id("aIecCode")).sendKeys("ABC6581345");
	    
	    // Enter IEC Branch Code
	    WebElement branchCode=driver.findElement(By.id("aIecBranchCode"));
	    branchCode.clear();
	    branchCode.sendKeys("123");
	    
	    Thread.sleep(1000);
	    
	    // Select GST as "Yes"
	    WebElement gstYes=driver.findElement(By.id("gstYes"));
	    gstYes.click();
	    
	    // Select GST as "No"
	  //  WebElement gstNo=driver.findElement(By.id("gstNo"));
      //  gstNo.click();
	    
	    // Enter GST
	    driver.findElement(By.id("pGST")).sendKeys("09AAGCR6030E1ZJ"+Keys.ENTER);
	    
	    Thread.sleep(3000);
	    
	    // Edit Company Name (Optional)
	    WebElement orgName=driver.findElement(By.id("pOrgName"));
	    orgName.clear();
	    orgName.sendKeys("RannLabs Technology & Pvt Limited");
	    
	    // Edit Address (Optional)
	    WebElement address=driver.findElement(By.id("pAddress"));
	    address.clear();
	    address.sendKeys("619, Didi apartment, Tanjore, Andaman & Nicobar Islands");
	    
	    // Enter the Pincode
	    driver.findElement(By.id("pPincode")).sendKeys("613007"+Keys.ENTER);
	    
	    Thread.sleep(3000);
	    
	    // Enter the City
//	    driver.findElement(By.id("pCity")).sendKeys("Tanjore");
	    
	    // Enter the State
//      driver.findElement(By.id("pState")).sendKeys("tamil Nadu");
	    
	    // Select Organization Type
	    WebElement orgType = driver.findElement(By.id("organisationList"));
	    Select select_OrgType = new Select(orgType);
	    select_OrgType.selectByVisibleText("Government");
	    
	    Thread.sleep(3000);
	    
	    // Enter BP Code (Default - "Yes")
	    driver.findElement(By.id("referenceCode")).sendKeys("PRO63203");
	    
	    // Select No for BP Code 
	   	//    WebElement noBP=driver.findElement(By.xpath("//input[@id='no']"));
	   	//    noBP.click();
	    
	    // Upload PO Copy
	    WebElement poCopy = driver.findElement(By.xpath("//input[@name='POCopy']"));
	    poCopy.sendKeys("C:\\Users\\shris\\Downloads\\Iniesta (1).png");
	    
	    Thread.sleep(500);
	    
	    // Upload ID Proof
	    WebElement idProof = driver.findElement(By.xpath("//input[@name='IdProofFile']"));
	    idProof.sendKeys("C:\\Users\\shris\\Downloads\\Prodigisign Doc.pdf");
	    
	    Thread.sleep(500);
	    
	    // Upload IEC Certificate
	    WebElement iecProof = driver.findElement(By.xpath("//input[@name='IECCertificate']"));
	    iecProof.sendKeys("C:\\Users\\shris\\Downloads\\Prodigisign Doc.pdf");
	    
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

	    
// Preview Page
	    
	 // Screenshot of Preview Page
	    TakesScreenshot ts=(TakesScreenshot)driver;
		File dest=ts.getScreenshotAs(OutputType.FILE);
		File target=new File("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\DGFTSignatory_Preview_01.png");
		FileHandler.copy(dest,target);
		

		//Print eKYC ID on the Console
	    WebElement ekycElement=driver.findElement(By.xpath("//strong[contains(text(),'@dgft.prodigisign')]"));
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
		File trgt=new File("C:\\Users\\shris\\eclipse-workspace\\ProdigiSignApplyPortal\\Screenshorts\\DGFTSignatory_DSC_01.png");
		FileHandler.copy(dst,trgt);
		
		  //Print PID on the Console
	    WebElement pidElement = driver.findElement(By.id("swal2-title"));
	    System.out.println(pidElement.getText());

	    
	}

}