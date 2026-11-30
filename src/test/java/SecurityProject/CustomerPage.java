package SecurityProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CustomerPage {
	
	 WebDriver driver;

	    @BeforeClass
	    public void setup() throws Exception {

	        driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.get("https://demo.guru99.com/");

	        Thread.sleep(2000);
	    }

	    // TC01
	    @Test(priority = 1)
	    public void verifySecurityProjectOpen() throws Exception {

	        driver.findElement(By.linkText("Security Project")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("TC01 Passed - Security Project opened");
	    }

	    // TC02
	    @Test(priority = 2)
	    public void verifyUserIdField() throws Exception {

	        WebElement uid = driver.findElement(By.name("uid"));

	        uid.clear();
	        uid.sendKeys("1303");

	        Thread.sleep(1000);

	        Assert.assertEquals(uid.getAttribute("value"), "1303");

	        System.out.println("TC02 Passed - User ID entered");
	    }

	    // TC03
	    @Test(priority = 3)
	    public void verifyPasswordField() throws Exception {

	        WebElement pwd = driver.findElement(By.name("password"));

	        pwd.clear();
	        pwd.sendKeys("Guru99");

	        Thread.sleep(1000);

	        Assert.assertEquals(pwd.getAttribute("value"), "Guru99");

	        System.out.println("TC03 Passed - Password entered");
	    }

	    // TC04
	    @Test(priority = 4)
	    public void verifyLogin() throws Exception {

	        driver.findElement(By.name("btnLogin")).click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getPageSource().contains("Customer"));

	        System.out.println("TC04 Passed - Login successful");
	    }

	    // TC05
	    @Test(priority = 5)
	    public void verifyBalanceEnquiryPage() throws Exception {

	        driver.findElement(By.linkText("Balance Enquiry")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getCurrentUrl().contains("BalEnq"));

	        System.out.println("TC05 Passed - Balance Enquiry page opened");
	    }

	    // TC06
	    @Test(priority = 6)
	    public void verifyBalanceEnquirySubmit() throws Exception {

	        Select account =
	                new Select(driver.findElement(By.name("accountno")));

	        account.selectByVisibleText("3308");

	        Thread.sleep(1000);

	        driver.findElement(By.name("AccSubmit")).click();

	        Thread.sleep(3000);

	        Assert.assertFalse(
	                driver.getPageSource().contains("HTTP ERROR 500"),
	                "Defect: Balance Enquiry Submit leads to HTTP ERROR 500");

	        System.out.println("TC06 Failed - Balance not shown");
	    }

	    // TC07
	    @Test(priority = 7)
	    public void verifyMiniStatementPage() throws Exception {

	        driver.navigate().back();

	        Thread.sleep(2000);

	        driver.findElement(By.linkText("Mini Statement")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("MiniStatement"));

	        System.out.println("TC07 Passed - Mini Statement page opened");
	    }

	    // TC08
	    @Test(priority = 8)
	    public void verifyMiniStatementSubmit() throws Exception {

	        Select account =
	                new Select(driver.findElement(By.name("accountno")));

	        account.selectByVisibleText("3308");

	        Thread.sleep(1000);

	        driver.findElement(By.name("AccSubmit")).click();

	        Thread.sleep(3000);

	        Assert.assertTrue(
	                driver.getPageSource().contains("Mini Statement"),
	                "Defect: Mini Statement not displayed");

	        System.out.println("TC08 Failed - Mini statement not display");
	    }

	    // TC09
	    @Test(priority = 9)
	    public void verifyContactUsPage() throws Exception {

	        driver.navigate().back();

	        Thread.sleep(2000);

	        driver.findElement(By.linkText("Contact Us")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("contact"));

	        System.out.println("TC09 Passed - Contact Us page opened");
	    }

	    // TC10
	    @Test(priority = 10)
	    public void verifyNameField() throws Exception {

	        WebElement name =
	                driver.findElement(By.name("name"));

	        name.clear();
	        name.sendKeys("Anu");

	        Thread.sleep(1000);

	        Assert.assertEquals(
	                name.getAttribute("value"),
	                "Anu");

	        System.out.println("TC10 Passed");
	    }

	    // TC11
	    @Test(priority = 11)
	    public void verifyEmailField() throws Exception {

	        WebElement email =
	                driver.findElement(By.name("emailid"));

	        email.clear();
	        email.sendKeys("Anu@gmail.com");

	        Thread.sleep(1000);

	        Assert.assertEquals(
	                email.getAttribute("value"),
	                "Anu@gmail.com");

	        System.out.println("TC11 Passed");
	    }

	    // TC12
	    @Test(priority = 12)
	    public void verifyMobileNumberField() throws Exception {

	        WebElement mobile =
	                driver.findElement(By.name("telephoneno"));

	        mobile.clear();
	        mobile.sendKeys("1234567890");

	        Thread.sleep(1000);

	        Assert.assertEquals(
	                mobile.getAttribute("value"),
	                "1234567890");

	        System.out.println("TC12 Passed");
	    }

	    // TC13
	    @Test(priority = 13)
	    public void verifyMessageField() throws Exception {

	        WebElement message =
	                driver.findElement(By.name("addr"));

	        message.clear();
	        message.sendKeys("Abcdefghijklmnopqrstuvwxyz");

	        Thread.sleep(1000);

	        Assert.assertTrue(
	                message.getAttribute("value")
	                        .contains("Abc"));

	        System.out.println("TC13 Passed");
	    }

	    // TC14
	    @Test(priority = 14)
	    public void verifyFileUpload() throws Exception {

	        WebElement upload =
	                driver.findElement(By.id("fileToUpload"));

	        upload.sendKeys(
	                "D:\\Software Testing - Entri\\Assignment\\Q No 1 - c). Design at least 6 test cases (positive and negative) in a table format with fields Test Case ID, Description, Steps, Test Data, Expected Result..xlsx");

	        Thread.sleep(2000);

	        Assert.assertTrue(upload.isDisplayed());

	        System.out.println("TC14 Passed - File uploaded");
	    }

	    // TC15
	    @Test(priority = 15)
	    public void verifyHomeButton() throws Exception {

	        driver.findElement(By.linkText("Home")).click();

	        Thread.sleep(3000);

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("Customerhomepage"));

	        System.out.println("TC15 Passed - Home page opened");
	    }

	    @AfterClass
	    public void tearDown() throws Exception {

	        Thread.sleep(2000);

	        driver.quit();
	    }

}
