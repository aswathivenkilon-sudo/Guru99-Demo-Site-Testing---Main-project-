package TelecomProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddCustomer {

	WebDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com");

        Thread.sleep(2000);
    }

    // TC01
    @Test(priority = 1)
    public void verifyTelecomProjectOpen() throws Exception {

        driver.findElement(By.linkText("Telecom Project")).click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getTitle().length() > 0);

        System.out.println("TC01 Passed - Telecom Project opened");
    }

    // TC02
    @Test(priority = 2)
    public void verifyAddCustomerPageOpen() throws Exception {

        driver.findElement(By.linkText("Add Customer")).click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("addcustomer"));

        System.out.println("TC02 Passed - Add Customer page opened");
    }

    @Test(priority = 3)
    public void verifyBackgroundCheckRadioButton() throws Exception {

        WebElement done =
                driver.findElement(By.xpath("//input[@value='Done']"));

        done.click();

        Thread.sleep(1000);

        Assert.assertTrue(done.isSelected());

        System.out.println("TC03 Passed");
    }

    // TC04
    @Test(priority = 4)
    public void verifyBillingAddressFields() throws Exception {

        driver.findElement(By.id("fname"))
                .sendKeys("As");

        driver.findElement(By.id("lname"))
                .sendKeys("Ad");

        Thread.sleep(1000);

        Assert.assertEquals(
                driver.findElement(By.id("fname"))
                        .getAttribute("value"),
                "As");

        Assert.assertEquals(
                driver.findElement(By.id("lname"))
                        .getAttribute("value"),
                "Ad");

        System.out.println("TC04 Passed - First Name and Last Name entered");
    }

    // TC05
    @Test(priority = 5)
    public void verifyEmailField() throws Exception {

        WebElement email =
                driver.findElement(By.id("email"));

        email.sendKeys("Abc@gmail.com");

        Thread.sleep(1000);

        Assert.assertEquals(
                email.getAttribute("value"),
                "Abc@gmail.com");

        System.out.println("TC05 Passed - Email entered");
    }

    @Test(priority = 6)
    public void verifyAddressField() throws Exception {

        WebElement address =
                driver.findElement(By.name("addr"));

        address.click();

        Thread.sleep(500);

        address.sendKeys("Bf Co uhj Lpkm Oujk");

        Thread.sleep(1000);

        String value = address.getAttribute("value");

        System.out.println("Address = " + value);

        Assert.assertEquals(
                value,
                "Bf Co uhj Lpkm Oujk");

        System.out.println("TC06 Passed");
    }

    // TC07
    @Test(priority = 7)
    public void verifyMobileNumberField() throws Exception {

        WebElement mobile =
                driver.findElement(By.id("telephoneno"));

        mobile.sendKeys("3456789456");

        Thread.sleep(1000);

        Assert.assertEquals(
                mobile.getAttribute("value"),
                "3456789456");

        System.out.println("TC07 Passed - Mobile number entered");
    }

    // TC08
    @Test(priority = 8)
    public void verifySubmitButton() throws Exception {

        driver.findElement(By.name("submit"))
                .click();

        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Access Details")
                        ||
                driver.getPageSource()
                        .contains("Customer ID"));

        System.out.println("TC08 Passed - Customer details submitted");
    }

    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);

        driver.quit();
    }
	
}
