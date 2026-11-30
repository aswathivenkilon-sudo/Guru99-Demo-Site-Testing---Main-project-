package NewTours;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePage {
	
	WebDriver driver;

    // ================= SETUP =================
    @BeforeClass
    public void setup() throws Exception {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/newtours/");

        Thread.sleep(2000);
    }

    // ================= TC01 =================
    @Test(priority = 1)
    public void verifyHomePageNavigation() throws Exception {

        driver.findElement(By.linkText("Home")).click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getTitle().toLowerCase().contains("welcome"));

        System.out.println("TC01 Passed - Home page opened");
    }

    // ================= TC02 =================
    @Test(priority = 2)
    public void verifyLoginFields() {

        WebElement user = driver.findElement(By.name("userName"));
        WebElement pass = driver.findElement(By.name("password"));

        user.sendKeys("1303");
        pass.sendKeys("Guru99");

        Assert.assertEquals(user.getAttribute("value"), "1303");
        Assert.assertEquals(pass.getAttribute("value"), "Guru99");

        System.out.println("TC02 Passed - Input accepted");
    }

    // ================= TC03 =================
    @Test(priority = 3)
    public void verifyLoginSubmit() throws Exception {

        driver.findElement(By.name("submit")).click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getPageSource().length() > 0);

        System.out.println("TC03 Passed - Login attempted");
    }

    // ================= TC04 =================
    
    @Test(priority = 4)
    public void verifyFlightsPage() throws Exception {

        // Ensure login page context is correct
        driver.navigate().to("https://demo.guru99.com/test/newtours/");

        Thread.sleep(2000);

        // Login first (IMPORTANT)
        driver.findElement(By.name("userName")).sendKeys("1303");
        driver.findElement(By.name("password")).sendKeys("Guru99");
        driver.findElement(By.name("submit")).click();

        Thread.sleep(2000);

        // NOW click Flights
        driver.findElement(By.linkText("Flights")).click();

        Thread.sleep(2000);

        // Validation
        Assert.assertTrue(driver.getCurrentUrl().contains("reservation"));

        System.out.println("Flights clicked and page opened successfully");
    }

    // ================= TC05 =================
    @Test(priority = 5)
    public void verifyFlightDetailsDisplayed() {

        Assert.assertTrue(driver.getPageSource().contains("Flight"));

        System.out.println("TC05 Passed - Flight details displayed");
    }

    // ================= TC06 =================
    @Test(priority = 6)
    public void verifyOneWaySelection() {

        WebElement oneWay = driver.findElement(By.xpath("//input[@value='oneway']"));

        oneWay.click();

        Assert.assertTrue(oneWay.isSelected());
        System.out.println("TC06 Passed - One way selected");
    }

    // ================= TC07 =================
    @Test(priority = 7)
    public void verifyPassengerSelection() {

        Select passengers = new Select(driver.findElement(By.name("passCount")));

        passengers.selectByValue("1");

        Assert.assertEquals(passengers.getFirstSelectedOption().getText().trim(), "1");

        System.out.println("TC07 Passed - Passenger selected");
    }

    // ================= TC08 =================
    @Test(priority = 8)
    public void verifyContinueButton() throws Exception {

        driver.findElement(By.name("findFlights")).click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getPageSource().contains("Select Flight")
                || driver.getPageSource().contains("continue"));

        System.out.println("TC08 Passed - Continue clicked");
    }

    // ================= TC09 =================
    @Test(priority = 9)
    public void verifyHotelsUnderConstruction() {

        try {
            driver.findElement(By.linkText("Hotels")).click();

            System.out.println("TC09 Failed - Should be under construction");

            Assert.fail();

        } catch (Exception e) {

            System.out.println("TC09 Passed - Hotels under construction (expected)");
        }
    }

    // ================= TC10 =================
    @Test(priority = 10)
    public void verifyCarRentalsUnderConstruction() {

        try {
            driver.findElement(By.linkText("Car Rentals")).click();

            System.out.println("TC10 Failed - Should be under construction");

            Assert.fail();

        } catch (Exception e) {

            System.out.println("TC10 Passed - Car Rentals under construction (expected)");
        }
    }

    // ================= TC11 =================
    @Test(priority = 11)
    public void verifyDestinationsUnderConstruction() {

        try {
            driver.findElement(By.linkText("Destinations")).click();

            System.out.println("TC11 Failed - Should be under construction");

            Assert.fail();

        } catch (Exception e) {

            System.out.println("TC11 Passed - Destinations under construction (expected)");
        }
    }

    // ================= TEARDOWN =================
    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);
        driver.quit();
    }

}
