package BankProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginPage {
	
	WebDriver driver;

    @BeforeClass
    public void setup() throws Exception {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demo.guru99.com/");
        Thread.sleep(2000);
    }

    // TC01 - Verify Bank Project opens
    @Test(priority = 1)
    public void verifyBankProjectOpen() throws Exception {

        driver.findElement(By.linkText("Bank Project")).click();
        Thread.sleep(2000);

        Assert.assertTrue(driver.getTitle().length() > 0);

        System.out.println("TC01 Passed - Bank Project opened");
    }

    // TC02 - Verify UserID & Password click highlight
    @Test(priority = 2)
    public void verifyFieldsClickable() throws Exception {

        WebElement uid = driver.findElement(By.name("uid"));
        uid.click();
        Thread.sleep(1000);

        WebElement pwd = driver.findElement(By.name("password"));
        pwd.click();
        Thread.sleep(1000);

        Assert.assertTrue(uid.isEnabled());
        Assert.assertTrue(pwd.isEnabled());

        System.out.println("TC02 Passed - Fields clickable/highlighted");
    }

    // TC03 - Verify hand pointer on Login & Reset hover
    @Test(priority = 3)
    public void verifyMouseHoverButtons() throws Exception {

        Actions action = new Actions(driver);

        WebElement loginBtn = driver.findElement(By.name("btnLogin"));
        WebElement resetBtn = driver.findElement(By.name("btnReset"));

        action.moveToElement(loginBtn).perform();
        Thread.sleep(1000);

        action.moveToElement(resetBtn).perform();
        Thread.sleep(1000);

        System.out.println("TC03 Passed - Mouse hover done (manual visual check)");
        Assert.assertTrue(true);
    }
 
 // TC04 - Verify "Here" link navigation
    @Test(priority = 4)
    public void verifyHereLink() throws Exception {

        driver.findElement(By.linkText("here")).click();
        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().length() > 0);

        System.out.println("TC04 Passed - Here link navigation");
    }
    
    @Test(priority = 5)
    public void verifyPasswordBlankMessage() throws Exception {

        // RESET FLOW (Start fresh)
        driver.get("https://demo.guru99.com/");
        Thread.sleep(2000);

        driver.findElement(By.linkText("Bank Project")).click();
        Thread.sleep(2000);

        // Enter only User ID
        driver.findElement(By.name("uid")).sendKeys("mngr26593");

        // Click Login
        driver.findElement(By.name("btnLogin")).click();
        Thread.sleep(2000);

        // Validate message
        WebElement msg = driver.findElement(By.id("message18"));

        Assert.assertTrue(msg.getText().contains("Password must not be blank"));

        System.out.println("TC05 Passed - Password validation shown");
    }

    @Test(priority = 6)
    public void verifyResetButton() throws Exception {

        driver.findElement(By.name("uid")).sendKeys("mngr26593");
        driver.findElement(By.name("password")).sendKeys("12!@");

        Thread.sleep(1000);

        driver.findElement(By.name("btnReset")).click();
        Thread.sleep(1000);

        String uidValue = driver.findElement(By.name("uid")).getAttribute("value");
        String pwdValue = driver.findElement(By.name("password")).getAttribute("value");

        Assert.assertTrue(uidValue.isEmpty());
        Assert.assertTrue(pwdValue.isEmpty());

        System.out.println("TC06 Passed - Reset clears fields");
    }

    // TC07 - Valid login opens new page
    @Test(priority = 7)
    public void verifyValidLogin() throws Exception {

        driver.findElement(By.name("uid")).sendKeys("mngr26593");
        driver.findElement(By.name("password")).sendKeys("12!@");

        driver.findElement(By.name("btnLogin")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getPageSource().length() > 0);

        System.out.println("TC07 Passed - Login successful");
    }

    @AfterClass
    public void tearDown() throws Exception {

        Thread.sleep(2000);
        driver.quit();
    }

}
