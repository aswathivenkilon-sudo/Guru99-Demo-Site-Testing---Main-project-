package BankProject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class NewAccount {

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

    @Test(priority = 1)
    public void verifyNewAccountPageOpen() throws Exception {

        Thread.sleep(3000);

        WebElement newAccount =
                driver.findElement(By.xpath("//a[@href='addAccount.php']"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", newAccount);

        Thread.sleep(1000);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", newAccount);

        Thread.sleep(3000);

        System.out.println("Current URL : " + driver.getCurrentUrl());

        Assert.assertTrue(driver.getCurrentUrl().contains("addAccount"));

        System.out.println("TC01 Passed - New Account page opened");
    }

    // TC02 - Verify required headings and fields
    @Test(priority = 2)
    public void verifyRequiredFieldsDisplayed() throws Exception {

        Assert.assertTrue(
                driver.getPageSource().contains("Customer id"));

        Assert.assertTrue(
                driver.getPageSource().contains("Account type"));

        Assert.assertTrue(
                driver.getPageSource().contains("Initial deposit"));

        System.out.println("TC02 Passed - Required fields displayed");
    }

    // TC03 - Verify Account Type dropdown
    @Test(priority = 3)
    public void verifyAccountTypeDropdown() throws Exception {

        Select accountType =
                new Select(driver.findElement(By.name("selaccount")));

        accountType.selectByVisibleText("current");

        Assert.assertEquals(
                accountType.getFirstSelectedOption().getText(),
                "current");

        System.out.println("TC03 Passed - Current account selected");
    }

    
    @Test(priority = 4)
    public void verifyInitialDepositField() throws Exception {

        WebElement deposit =
                driver.findElement(By.name("inideposit"));

        // Enter alphabets
        deposit.clear();
        deposit.sendKeys("ASDF");

        Thread.sleep(1000);

        String value = deposit.getAttribute("value");

        // Expected: field should reject alphabets
        Assert.assertEquals(
                value,
                "",
                "Defect: Initial Deposit field accepts alphabets");

        System.out.println("TC04 Failed - Initial Deposit accepts characters & numbers");
    }

    @Test(priority = 5)
    public void verifySubmitButton() throws Exception {

        // Customer ID
        driver.findElement(By.name("cusid"))
                .sendKeys("12345");

        // Account Type
        Select accountType =
                new Select(driver.findElement(By.name("selaccount")));

        accountType.selectByVisibleText("current");

        // Initial Deposit
        driver.findElement(By.name("inideposit"))
                .sendKeys("60000");

        // Submit
        driver.findElement(By.name("button2"))
                .click();

        Thread.sleep(3000);

        // Verify successful account creation
        Assert.assertTrue(
                driver.getPageSource()
                      .contains("Account Generated Successfully"),
                "Defect: Account was not created successfully");

        System.out.println("TC05 failed - Account was not created successfully");
    
    }

    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);

        driver.quit();
    }
	
}
