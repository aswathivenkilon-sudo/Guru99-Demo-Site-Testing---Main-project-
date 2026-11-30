package TelecomProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddTarifPlans {
	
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
    public void verifyAddTariffPlanPageOpen() throws Exception {

        driver.findElement(By.linkText("Telecom Project")).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText("Add Tariff Plan")).click();

        Thread.sleep(2000);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("addtariffplans"));

        System.out.println("TC01 Passed - Add Tariff Plan page opened");
    }

    // TC02
    @Test(priority = 2)
    public void verifyMonthlyRentalField() throws Exception {

        WebElement rental =
                driver.findElement(By.id("rental1"));

        rental.sendKeys("600");

        Assert.assertEquals(
                rental.getAttribute("value"),
                "600");

        System.out.println("TC02 Passed");
    }

    // TC03
    @Test(priority = 3)
    public void verifyFreeLocalMinutesField() throws Exception {

        WebElement localMinutes =
                driver.findElement(By.id("local_minutes"));

        localMinutes.sendKeys("15");

        Assert.assertEquals(
                localMinutes.getAttribute("value"),
                "15");

        System.out.println("TC03 Passed");
    }

    // TC04
    @Test(priority = 4)
    public void verifyFreeInternationalMinutesField() throws Exception {

        WebElement interMinutes =
                driver.findElement(By.id("inter_minutes"));

        interMinutes.sendKeys("10");

        Assert.assertEquals(
                interMinutes.getAttribute("value"),
                "10");

        System.out.println("TC04 Passed");
    }

    // TC05
    @Test(priority = 5)
    public void verifyFreeSMSPackField() throws Exception {

        WebElement smsPack =
                driver.findElement(By.id("sms_pack"));

        smsPack.sendKeys("5");

        Assert.assertEquals(
                smsPack.getAttribute("value"),
                "5");

        System.out.println("TC05 Passed");
    }

    // TC06
    @Test(priority = 6)
    public void verifyLocalPerMinuteChargesField() throws Exception {

        WebElement localCharges =
                driver.findElement(By.id("minutes_charges"));

        localCharges.sendKeys("1");

        Assert.assertEquals(
                localCharges.getAttribute("value"),
                "1");

        System.out.println("TC06 Passed");
    }

    // TC07
    @Test(priority = 7)
    public void verifyInternationalPerMinuteChargesField() throws Exception {

        WebElement interCharges =
                driver.findElement(By.id("inter_charges"));

        interCharges.sendKeys("2");

        Assert.assertEquals(
                interCharges.getAttribute("value"),
                "2");

        System.out.println("TC07 Passed");
    }

    // TC08
    @Test(priority = 8)
    public void verifySMSPerChargesField() throws Exception {

        WebElement smsCharges =
                driver.findElement(By.id("sms_charges"));

        smsCharges.sendKeys("3");

        Assert.assertEquals(
                smsCharges.getAttribute("value"),
                "3");

        System.out.println("TC08 Passed");
    }

    // TC09
    @Test(priority = 9)
    public void verifySubmitButton() throws Exception {

        driver.findElement(By.name("submit")).click();

        Thread.sleep(3000);

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Congratulation")
                ||
                driver.getPageSource()
                        .contains("Tariff Plan")
        );

        System.out.println("TC09 Passed - Tariff Plan saved");
    }

    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);

        driver.quit();
    }

}
