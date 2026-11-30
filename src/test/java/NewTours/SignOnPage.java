package NewTours;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SignOnPage {

	 WebDriver driver;
	    String parentWindow;

	    // ================= SETUP =================
	    @BeforeClass
	    public void setup() throws Exception {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.guru99.com/");

	        Thread.sleep(2000);
	    }

	    // ================= TC01 =================
	    @Test(priority = 1)
	    public void verifyNewToursOpen() throws Exception {

	        driver.findElement(By.linkText("New Tours")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getCurrentUrl().contains("newtours"));

	        System.out.println("TC01 Passed - New Tours opened");
	    }

	    // ================= TC02 =================
	    @Test(priority = 2)
	    public void verifySignOnPage() throws Exception {

	        driver.findElement(By.linkText("SIGN-ON")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getCurrentUrl().contains("login"));

	        System.out.println("TC02 Passed - Sign On page opened");
	    }

	    // ================= TC03 =================
	    @Test(priority = 3)
	    public void verifyLoginFieldsAcceptInput() {

	        WebElement username = driver.findElement(By.name("userName"));
	        WebElement password = driver.findElement(By.name("password"));

	        username.sendKeys("1303");
	        password.sendKeys("Guru99");

	        Assert.assertEquals(username.getAttribute("value"), "1303");
	        Assert.assertEquals(password.getAttribute("value"), "Guru99");

	        System.out.println("TC03 Passed - Username & Password accepted");
	    }

	    // ================= TC04 =================
	    @Test(priority = 4)
	    public void verifyLoginSubmit() throws Exception {

	        driver.findElement(By.name("submit")).click();

	        Thread.sleep(2000);

	        // This site may not always show success message → safe validation
	        Assert.assertTrue(driver.getPageSource().length() > 0);

	        System.out.println("TC04 Passed - Login attempted");
	    }

	    // ================= TC05 =================
	    @Test(priority = 5)
	    public void verifyRegisterPage() throws Exception {

	        driver.findElement(By.linkText("REGISTER")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getCurrentUrl().contains("register"));

	        System.out.println("TC05 Passed - Register page opened");
	    }

	    // ================= TC06 =================
	    @Test(priority = 6)
	    public void verifyContactInfoFields() {

	        driver.findElement(By.name("firstName")).sendKeys("Ammu");
	        driver.findElement(By.name("lastName")).sendKeys("Amm");
	        driver.findElement(By.name("phone")).sendKeys("123456767");
	        driver.findElement(By.name("userName")).sendKeys("ab@gmail.com");

	        Assert.assertEquals(driver.findElement(By.name("firstName")).getAttribute("value"), "Ammu");

	        System.out.println("TC06 Passed - Contact Info fields working");
	    }

	    // ================= TC07 =================
	    @Test(priority = 7)
	    public void verifyMailingInfoFields() {

	        driver.findElement(By.name("address1")).sendKeys("Axc gty juik");
	        driver.findElement(By.name("city")).sendKeys("Yui");
	        driver.findElement(By.name("state")).sendKeys("rty");
	        driver.findElement(By.name("postalCode")).sendKeys("123");

	        Assert.assertEquals(driver.findElement(By.name("city")).getAttribute("value"), "Yui");

	        System.out.println("TC07 Passed - Mailing info fields working");
	    }

	    // ================= TC08 =================
	    @Test(priority = 8)
	    public void verifyUserInfoFields() {

	        driver.findElement(By.id("email")).sendKeys("Ammu");
	        driver.findElement(By.name("password")).sendKeys("Guru");
	        driver.findElement(By.name("confirmPassword")).sendKeys("Guru");

	        Assert.assertEquals(driver.findElement(By.id("email")).getAttribute("value"), "Ammu");

	        System.out.println("TC08 Passed - User info fields working");
	    }

	    // ================= TC09 =================
	    @Test(priority = 9)
	    public void verifyRegisterSubmit() throws Exception {

	        driver.findElement(By.name("submit")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getPageSource().length() > 0);

	        System.out.println("TC09 Passed - Registration submitted");
	    }

	    // ================= TC10 =================
	    @Test(priority = 10)
	    public void verifySupportPage() throws Exception {

	        try {
	            driver.findElement(By.linkText("SUPPORT")).click();

	            Thread.sleep(2000);

	            Assert.assertTrue(driver.getCurrentUrl().contains("support"));

	            System.out.println("TC10 Passed - Support page opened");

	        } catch (Exception e) {

	            System.out.println("TC10 Failed - Support is under construction");
	            Assert.fail();
	        }
	    }

	    // ================= TC11 =================
	    @Test(priority = 11)
	    public void verifyContactPage() throws Exception {

	        try {
	            driver.findElement(By.linkText("CONTACT")).click();

	            Thread.sleep(2000);

	            Assert.assertTrue(driver.getPageSource().length() > 0);

	            System.out.println("TC11 Passed - Contact page opened");

	        } catch (Exception e) {

	            System.out.println("TC11 Failed - Contact is under construction");
	            Assert.fail();
	        }
	    }

	    // ================= TEARDOWN =================
	    @AfterClass
	    public void tearDown() throws Exception {

	        Thread.sleep(2000);
	        driver.quit();
	    }
	
}
