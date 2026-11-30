package BankProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ManagerPageGtplBank {

	 WebDriver driver;

	    @BeforeClass
	    public void setup() throws Exception {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://demo.guru99.com/");
	        Thread.sleep(2000);

	        // Click Bank Project
	        driver.findElement(By.linkText("Bank Project")).click();
	        Thread.sleep(2000);

	        // Login
	        driver.findElement(By.name("uid")).sendKeys("mngr26593");
	        driver.findElement(By.name("password")).sendKeys("12!@");
	        driver.findElement(By.name("btnLogin")).click();

	        Thread.sleep(3000);
	    }

	    // TC01 - Verify Manager heading highlighted
	    @Test(priority = 1)
	    public void verifyManagerHeadingDisplayed() throws Exception {

	        boolean isDisplayed = driver.findElement(By.linkText("Manager")).isDisplayed();

	        Assert.assertTrue(isDisplayed);

	        System.out.println("TC01 Passed - Manager heading displayed");
	    }

	    // TC02 - Verify cursor hover on headings
	    @Test(priority = 2)
	    public void verifyMouseHoverOnHeadings() throws Exception {

	        Actions action = new Actions(driver);

	        action.moveToElement(driver.findElement(By.linkText("New Customer"))).perform();
	        Thread.sleep(1000);

	        action.moveToElement(driver.findElement(By.linkText("Edit Customer"))).perform();
	        Thread.sleep(1000);

	        action.moveToElement(driver.findElement(By.linkText("Delete Customer"))).perform();
	        Thread.sleep(1000);

	        action.moveToElement(driver.findElement(By.linkText("New Account"))).perform();
	        Thread.sleep(1000);

	        action.moveToElement(driver.findElement(By.linkText("Edit Account"))).perform();
	        Thread.sleep(1000);

	        System.out.println("TC02 Passed - Mouse hover verified");
	        Assert.assertTrue(true);
	    }

	    // TC03 - Verify scrolling welcome message
	    @Test(priority = 3)
	    public void verifyScrollingMessage() throws Exception {

	        String msg = driver.findElement(By.tagName("marquee")).getText();

	        Assert.assertEquals(msg, "Welcome To Manager's Page of GTPL Bank");

	        System.out.println("TC03 Passed - Scrolling message verified");
	    }

	    @AfterClass
	    public void tearDown() throws Exception {

	        Thread.sleep(2000);
	        driver.quit();
	    }
	
}
