package PaymentGatewayProject;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PaymentGateway {
	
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
    public void verifyPaymentGatewayProjectOpen() throws Exception {

        driver.findElement(By.linkText("Payment Gateway Project")).click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("payment-gateway"));

        System.out.println("TC01 Passed - Payment Gateway page opened");
    }

    // ================= TC02 =================
    @Test(priority = 2)
    public void verifyGenerateCardNumberOpensNewWindow() throws Exception {

        parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Generate Card Number")).click();

        Thread.sleep(2000);

        switchWindow(parentWindow);

        Assert.assertTrue(driver.getPageSource().contains("Card Number"));

        System.out.println("TC02 Passed - Generate Card Number opened");
    }

    // ================= TC03 =================
    @Test(priority = 3)
    public void verifyCardImageDisplayed() {

        WebElement img = driver.findElement(By.xpath("//img[contains(@src,'card')]"));

        Assert.assertTrue(img.isDisplayed());

        System.out.println("TC03 Passed - Card image displayed");
    }

    // ================= TC04 =================
    @Test(priority = 4)
    public void verifyCardDetailsDisplayed() {

        Assert.assertTrue(driver.getPageSource().contains("Card Number"));
        Assert.assertTrue(driver.getPageSource().contains("CVV"));
        Assert.assertTrue(driver.getPageSource().contains("Exp"));
        Assert.assertTrue(driver.getPageSource().contains("$"));

        System.out.println("TC04 Passed - Card details displayed");
    }

    // ================= TC05 =================
    @Test(priority = 5)
    public void verifyBackOrCartOption() throws Exception {

        try {
            driver.findElement(By.linkText("Back")).click();
            System.out.println("TC05 Passed - Back option found");
        } catch (Exception e) {

            System.out.println("No back option find - Failed");

            driver.findElement(By.linkText("Cart")).click();
        }

        Thread.sleep(2000);
    }

    // ================= TC06 =================
    @Test(priority = 6)
    public void verifyCheckCreditCardLimitPage() throws Exception {

        driver.findElement(By.linkText("Check Credit Card Limit")).click();

        Thread.sleep(2000);

        switchWindow(parentWindow);

        Assert.assertTrue(driver.getPageSource().contains("Credit"));

        System.out.println("TC06 Passed - Credit Card Limit page opened");
    }

    // ================= TC07 =================
    @Test(priority = 7)
    public void verifyEnterCreditCardNumber() {

        WebElement card = driver.findElement(By.name("card_nmuber"));

        card.sendKeys("4036742148849893");

        Assert.assertEquals(card.getAttribute("value"), "4036742148849893");

        System.out.println("TC07 Passed - Card number accepted");
    }

    // ================= TC08 =================
    @Test(priority = 8)
    public void verifySubmitAndCart() throws Exception {

        driver.findElement(By.name("submit")).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText("Cart")).click();

        System.out.println("TC08 Passed - Submit & Cart clicked");
    }

    // ================= TC09 =================
    @Test(priority = 9)
    public void verifyCartPageDisplayed() {

        Assert.assertTrue(driver.getPageSource().contains("Toy"));

        System.out.println("TC09 Passed - Cart page displayed");
    }

    // ================= TC10 =================
    @Test(priority = 10)
    public void verifyQuantityUpdate() {

        Select qty = new Select(driver.findElement(By.name("quantity")));

        qty.selectByValue("1");

        Assert.assertEquals(qty.getFirstSelectedOption().getText(), "1");

        System.out.println("TC10 Passed - Quantity updated");
    }

    // ================= TC11 =================
    @Test(priority = 11)
    public void verifyBuyNowButton() {

        driver.findElement(By.name("submit")).click();

        Assert.assertTrue(driver.getPageSource().contains("Pay"));

        System.out.println("TC11 Passed - Buy Now clicked");
    }

    // ================= TC12 =================
    @Test(priority = 12)
    public void verifyCardNumberInput() {

        WebElement card = driver.findElement(By.name("card_nmuber"));

        card.clear();
        card.sendKeys("4036742148849893");

        Assert.assertTrue(card.getAttribute("value").length() > 0);

        System.out.println("TC12 Passed - Card input accepted");
    }

    // ================= TC13 =================
    @Test(priority = 13)
    public void verifyMonthSelection() {

        Select month = new Select(driver.findElement(By.name("month")));

        month.selectByValue("6");

        Assert.assertEquals(month.getFirstSelectedOption().getAttribute("value"), "6");

        System.out.println("TC13 Passed - Month selected");
    }

    // ================= TC14 =================
    @Test(priority = 14)
    public void verifyYearSelection() {

        Select year = new Select(driver.findElement(By.name("year")));

        year.selectByValue("2027");

        Assert.assertEquals(year.getFirstSelectedOption().getAttribute("value"), "2027");

        System.out.println("TC14 Passed - Year selected");
    }

    // ================= TC15 =================
    @Test(priority = 15)
    public void verifyCVVInput() {

        WebElement cvv = driver.findElement(By.name("cvv_code"));

        cvv.sendKeys("269");

        Assert.assertEquals(cvv.getAttribute("value"), "269");

        System.out.println("TC15 Passed - CVV entered");
    }

    // ================= TC16 =================
    @Test(priority = 16)
    public void verifyPaymentSuccess() throws Exception {

        driver.findElement(By.name("submit")).click();

        Thread.sleep(2000);

        Assert.assertTrue(
                driver.getPageSource().contains("success")
                        || driver.getPageSource().contains("complete")
                        || driver.getPageSource().contains("paid")
        );

        System.out.println("TC16 Passed - Payment completed");
    }

    // ================= WINDOW HANDLING =================
    public void switchWindow(String parent) {

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {

            if (!win.equals(parent)) {

                driver.switchTo().window(win);
            }
        }
    }

    // ================= TEARDOWN =================
    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);

        driver.quit();
    }

}
