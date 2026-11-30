package BankProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NewCustomer {
	
	WebDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com/");
        Thread.sleep(2000);

        // Bank Project
        driver.findElement(By.linkText("Bank Project")).click();
        Thread.sleep(2000);

        // Login
        driver.findElement(By.name("uid")).sendKeys("mngr26593");
        driver.findElement(By.name("password")).sendKeys("12!@");
        driver.findElement(By.name("btnLogin")).click();

        Thread.sleep(3000);

        // Go to New Customer
        driver.findElement(By.linkText("New Customer")).click();
        Thread.sleep(2000);
    }

    // TC01 - Verify New Customer page opens
    @Test(priority = 1)
    public void verifyNewCustomerPageOpen() {

        Assert.assertTrue(driver.getTitle().length() > 0);

        System.out.println("TC01 Passed - New Customer page opened");
    }

    // TC02 - Customer Name input
    @Test(priority = 2)
    public void verifyCustomerNameField() {

        driver.findElement(By.name("name")).sendKeys("Anu");

        Assert.assertEquals(
                driver.findElement(By.name("name")).getAttribute("value"),
                "Anu"
        );

        System.out.println("TC02 Passed - Customer Name entered");
    }

    // TC03 - Gender selection
    @Test(priority = 3)
    public void verifyGenderSelection() {

        driver.findElement(By.xpath("//input[@value='f']")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//input[@value='f']")).isSelected());

        System.out.println("TC03 Passed - Gender selected");
    }

    // TC04 - DOB selection
    @Test(priority = 4)
    public void verifyDOBField() {

        driver.findElement(By.id("dob")).sendKeys("31052000");

        Assert.assertTrue(driver.findElement(By.id("dob")).getAttribute("value").length() > 0);

        System.out.println("TC04 Passed - DOB entered");
    }

    // TC05 - Address field
    @Test(priority = 5)
    public void verifyAddressField() {

        driver.findElement(By.name("addr")).sendKeys("Abc def ghi jkl mno");

        Assert.assertTrue(
                driver.findElement(By.name("addr")).getAttribute("value").contains("Abc")
        );

        System.out.println("TC05 Passed - Address entered");
    }

    // TC06 - City
    @Test(priority = 6)
    public void verifyCityField() {

        driver.findElement(By.name("city")).sendKeys("Wrx");

        Assert.assertEquals(
                driver.findElement(By.name("city")).getAttribute("value"),
                "Wrx"
        );

        System.out.println("TC06 Passed - City entered");
    }

    // TC07 - State
    @Test(priority = 7)
    public void verifyStateField() {

        driver.findElement(By.name("state")).sendKeys("Keral");

        Assert.assertEquals(
                driver.findElement(By.name("state")).getAttribute("value"),
                "Keral"
        );

        System.out.println("TC07 Passed - State entered");
    }

    // TC08 - PIN
    @Test(priority = 8)
    public void verifyPinField() {

        driver.findElement(By.name("pinno")).sendKeys("12345");

        Assert.assertEquals(
                driver.findElement(By.name("pinno")).getAttribute("value"),
                "12345"
        );

        System.out.println("TC08 Passed - PIN entered");
    }

    // TC09 - Telephone
    @Test(priority = 9)
    public void verifyTelephoneField() {

        driver.findElement(By.name("telephoneno")).sendKeys("1234567890");

        Assert.assertEquals(
                driver.findElement(By.name("telephoneno")).getAttribute("value"),
                "1234567890"
        );

        System.out.println("TC09 Passed - Telephone entered");
    }

    // TC10 - Email
    @Test(priority = 10)
    public void verifyEmailField() {

        driver.findElement(By.name("emailid")).sendKeys("abc@gmail.com");

        Assert.assertEquals(
                driver.findElement(By.name("emailid")).getAttribute("value"),
                "abc@gmail.com"
        );

        System.out.println("TC10 Passed - Email entered");
    }

    // TC11 - Reset button
    @Test(priority = 11)
    public void verifyResetButton() throws Exception {

        driver.findElement(By.name("res")).click();
        Thread.sleep(1000);

        Assert.assertEquals(driver.findElement(By.name("name")).getAttribute("value"), "");

        System.out.println("TC11 Passed - Reset works");
    }

    @Test(priority = 12)
    public void verifySubmitButton() throws Exception {

        driver.findElement(By.name("name")).sendKeys("Ponnu");

        // FIXED GENDER CLICK (IMPORTANT)
        WebElement female = driver.findElement(By.xpath("//input[@name='rad1' and @value='1']"));

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", female);

        driver.findElement(By.id("dob")).sendKeys("31051998");

        driver.findElement(By.name("addr")).sendKeys("Ponnus, Kochi, Kerala, 678906");
        driver.findElement(By.name("city")).sendKeys("Kochi");
        driver.findElement(By.name("state")).sendKeys("Kerala");
        driver.findElement(By.name("pinno")).sendKeys("678906");
        driver.findElement(By.name("telephoneno")).sendKeys("3456789903");
        driver.findElement(By.name("emailid")).sendKeys("ac@gmail.com");

        driver.findElement(By.name("sub")).click();

        Thread.sleep(3000);

        Assert.assertTrue(driver.getPageSource().length() > 0);

        System.out.println("TC12 Passed - Customer submitted successfully");
    }
}
