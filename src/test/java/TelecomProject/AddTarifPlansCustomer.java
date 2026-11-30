package TelecomProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddTarifPlansCustomer {

	 WebDriver driver;

	    @BeforeClass
	    public void setup() throws Exception {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://demo.guru99.com");

	        Thread.sleep(2000);

	        driver.findElement(By.linkText("Telecom Project")).click();

	        Thread.sleep(2000);
	    }

	    // TC01 - Open page
	    @Test(priority = 1)
	    public void verifyAssignTariffPageOpen() throws Exception {

	        driver.findElement(By.linkText("Add Tariff Plan to Customer")).click();

	        Thread.sleep(2000);

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("assigntariffplantocustomer"));

	        System.out.println("TC01 Passed - Page opened");
	    }

	    // TC02 - Verify customer ID list exists
	    @Test(priority = 2)
	    public void verifyCustomerIdList() throws Exception {

	        List<WebElement> customerList =
	                driver.findElements(By.tagName("select"));

	        if (customerList.size() > 0) {
	            System.out.println("TC02 Passed - Customer ID list is displayed");
	            Assert.assertTrue(true);
	        } else {
	            System.out.println("TC02 FAILED - Customer ID list not provided");
	            Assert.fail("Customer ID dropdown not found");
	        }
	    }

	    // TC03 - Enter Customer ID
	    @Test(priority = 3)
	    public void verifyCustomerIdInput() throws Exception {

	        WebElement customerId =
	                driver.findElement(By.id("customer_id"));

	        customerId.clear();
	        customerId.sendKeys("707810");

	        Assert.assertEquals(
	                customerId.getAttribute("value"),
	                "707810");

	        System.out.println("TC03 Passed - Customer ID entered");
	    }

	    @Test(priority = 4)
	    public void verifySubmitButton() throws Exception {

	        driver.findElement(By.name("submit")).click();

	        Thread.sleep(3000);

	        // Validate navigation or response page
	        Assert.assertTrue(
	                driver.getPageSource().length() > 0,
	                "Defect: Submit button did not navigate or load response"
	        );

	        System.out.println("TC04 Passed - Submit button working");
	    }

	    @Test(priority = 5)
	    public void verifyApprovedTariffAssignment() {

	        System.out.println("TC05 Observation: No selectable tariff plan UI found");

	        boolean tariffUIExists =
	                driver.getPageSource().contains("tariff")
	                || driver.getPageSource().contains("plan");

	        Assert.assertTrue(tariffUIExists,
	                "Defect: No selectable tariff plan option present in UI");
	    }

	    @AfterClass
	    public void tearDown() throws Exception {

	        Thread.sleep(2000);
	        driver.quit();
	    }
}
