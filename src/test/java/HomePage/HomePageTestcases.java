package HomePage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTestcases {
	
	WebDriver driver;

    // Open browser and URL only ONE TIME

    @BeforeClass
    public void setup() throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        Thread.sleep(1000);

        driver.get("https://demo.guru99.com/");

        Thread.sleep(2000);
    }

    // TESTCASE 1
    // Verify page opens with URL - PASS

    @Test(priority = 1)
    public void verifyPageOpen()
            throws InterruptedException {

        String actualURL = driver.getCurrentUrl();

        String expectedURL =
                "https://demo.guru99.com/";

        Assert.assertEquals(actualURL, expectedURL);

        System.out.println("Testcase 1 Passed");

        Thread.sleep(1000);
    }

    // TESTCASE 2
    // Verify all menu links visible - PASS

    @Test(priority = 2)
    public void verifyMenuLinksVisible()
            throws InterruptedException {

        List<WebElement> links =
                driver.findElements(By.tagName("a"));

        Assert.assertTrue(links.size() > 0);

        System.out.println("Total Links Found: "
                + links.size());

        System.out.println("Testcase 2 Passed");

        Thread.sleep(1000);
    }

    // TESTCASE 3
    // Verify Email field placeholder and valid email - PASS

    @Test(priority = 3)
    public void verifyEmailField()
            throws InterruptedException {

        WebElement emailField =
                driver.findElement(By.name("emailid"));

        String placeholder =
                emailField.getAttribute("placeholder");

        System.out.println("Placeholder: "
                + placeholder);

        emailField.clear();

        emailField.sendKeys("abc@gmail.com");

        Thread.sleep(1000);

        String enteredValue =
                emailField.getAttribute("value");

        Assert.assertEquals(
                enteredValue,
                "abc@gmail.com");

        System.out.println("Testcase 3 Passed");

        Thread.sleep(1000);
    }

    // TESTCASE 4
    // Verify Submit button clickable - PASS

    @Test(priority = 4)
    public void verifySubmitButton()
            throws InterruptedException {

        WebElement submitButton =
                driver.findElement(By.name("btnLogin"));

        Assert.assertTrue(submitButton.isEnabled());

        submitButton.click();

        Thread.sleep(2000);

        System.out.println("Testcase 4 Passed");

        Thread.sleep(1000);
    }

    // TESTCASE 5
    // Verify footer icons valid after submission - PASS

    @Test(priority = 5)
    public void verifyFooterIcons()
            throws InterruptedException {

        List<WebElement> footerLinks =
                driver.findElements(By.tagName("a"));

        Assert.assertTrue(footerLinks.size() > 0);

        System.out.println("Footer icons available");

        System.out.println("Testcase 5 Passed");

        Thread.sleep(1000);
    }

    // TESTCASE 6
    // Verify hand pointer displayed on hover - PASS

    @Test(priority = 6)
    public void verifyHoverPointer()
            throws InterruptedException {

        WebElement icon =
                driver.findElement(By.tagName("a"));

        String cursorValue =
                icon.getCssValue("cursor");

        Assert.assertTrue(
                cursorValue.contains("pointer"));

        System.out.println("Hand pointer displayed");

        System.out.println("Testcase 6 Passed");

        Thread.sleep(1000);
    }

    // TESTCASE 7
    // Verify About section displayed - FAIL

    @Test(priority = 7)
    public void verifyAboutSection()
            throws InterruptedException {

        List<WebElement> aboutSection =
                driver.findElements(
                        By.xpath("//*[contains(text(),'About')]"));

        Assert.assertTrue(aboutSection.size() > 0);

        System.out.println("Testcase 7 Completed");

        Thread.sleep(1000);
    }

    // TESTCASE 8
    // Verify homepage icon visible after submission - FAIL

    @Test(priority = 8)
    public void verifyHomeIcon()
            throws InterruptedException {

        List<WebElement> homeIcon =
                driver.findElements(
                        By.xpath("//img[contains(@src,'home')]"));

        Assert.assertTrue(homeIcon.size() > 0);

        System.out.println("Testcase 8 Completed");

        Thread.sleep(1000);
    }

    // Close browser only ONE TIME

    @AfterClass
    public void tearDown()
            throws InterruptedException {

        Thread.sleep(1000);

        driver.quit();
    }

}
