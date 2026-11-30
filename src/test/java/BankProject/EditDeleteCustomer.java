package BankProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class EditDeleteCustomer {
	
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

    // TC01 - Verify Edit Customer page opens
    @Test(priority = 1)
    public void verifyEditCustomerPageOpen() throws Exception {

        driver.findElement(By.linkText("Edit Customer")).click();
        Thread.sleep(2000);

        Assert.assertTrue(
                driver.findElement(By.name("cusid")).isDisplayed());

        System.out.println("TC01 Passed - Edit Customer page opened");
    }

    // TC02 - Verify Customer ID field in Edit Customer page
    @Test(priority = 2)
    public void verifyEditCustomerField() throws Exception {

        Assert.assertTrue(
                driver.findElement(By.name("cusid")).isDisplayed());

        System.out.println("TC02 Passed - Customer ID field displayed");
    }

    // TC03 - Verify Customer ID field accepts input
    @Test(priority = 3)
    public void verifyEditCustomerInput() throws Exception {

        driver.findElement(By.name("cusid")).sendKeys("12345");

        String value =
                driver.findElement(By.name("cusid"))
                      .getAttribute("value");

        Assert.assertEquals(value, "12345");

        System.out.println("TC03 Passed - Customer ID accepts input");
    }

    // TC04 - Verify Delete Customer page opens
    @Test(priority = 4)
    public void verifyDeleteCustomerPageOpen() throws Exception {

        driver.findElement(By.linkText("Delete Customer")).click();
        Thread.sleep(2000);

        Assert.assertTrue(
                driver.findElement(By.name("cusid")).isDisplayed());

        System.out.println("TC04 Passed - Delete Customer page opened");
    }

    // TC05 - Verify Delete Customer field
    @Test(priority = 5)
    public void verifyDeleteCustomerField() throws Exception {

        Assert.assertTrue(
                driver.findElement(By.name("cusid")).isDisplayed());

        System.out.println("TC05 Passed - Delete Customer field displayed");
    }

    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);

        driver.quit();
    }

}
