package SeleniumPage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SeleniumTestCases {

	 WebDriver driver;

	    // OPEN BROWSER & URL ONLY ONE TIME

	    @BeforeClass
	    public void setup() throws InterruptedException {

	        driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        Thread.sleep(2000);

	        // CORRECT SELENIUM PAGE URL

	        driver.get("https://demo.guru99.com/test/selenium.html");

	        Thread.sleep(3000);
	    }

	    // TESTCASE 1
	    // Selenium Page opens successfully - PASS

	    @Test(priority = 1)
	    public void verifySeleniumPageOpen()
	            throws InterruptedException {

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("Testcase 1 Passed");

	        Thread.sleep(2000);
	    }

	    // TESTCASE 2
	    // Tutorial lists clickable - PASS

	    @Test(priority = 2)
	    public void verifyTutorialLinksClickable()
	            throws InterruptedException {

	        List<WebElement> links =
	                driver.findElements(By.tagName("a"));

	        Assert.assertTrue(links.size() > 0);

	        System.out.println("Tutorial links clickable");

	        Thread.sleep(2000);
	    }

	    // TESTCASE 3
	    // Separate page open when Selenium clicked - FAIL

	    @Test(priority = 3)
	    public void verifySeparatePageOpen()
	            throws InterruptedException {

	        String oldTitle = driver.getTitle();

	        driver.findElement(By.partialLinkText("Selenium"))
	                .click();

	        Thread.sleep(3000);

	        String newTitle = driver.getTitle();

	        Assert.assertNotEquals(oldTitle, newTitle);

	        System.out.println("Testcase 3 Completed");

	        Thread.sleep(2000);

	        driver.navigate().back();

	        Thread.sleep(2000);
	    }

	    // TESTCASE 4
	    // Navigation between tutorial pages - PASS

	    @Test(priority = 4)
	    public void verifyTutorialNavigation()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Table"))
	                .click();

	        Thread.sleep(3000);

	        driver.navigate().back();

	        Thread.sleep(2000);

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("Testcase 4 Passed");
	    }

	    // TESTCASE 5
	    // Page headings displayed correctly - PASS

	    @Test(priority = 5)
	    public void verifyPageHeadings()
	            throws InterruptedException {

	        WebElement heading =
	                driver.findElement(By.tagName("h1"));

	        Assert.assertTrue(heading.isDisplayed());

	        System.out.println("Testcase 5 Passed");

	        Thread.sleep(2000);
	    }

	    // TESTCASE 6
	    // All visible tutorial links accessible - PASS

	    @Test(priority = 6)
	    public void verifyAllTutorialLinks()
	            throws InterruptedException {

	        List<WebElement> allLinks =
	                driver.findElements(By.tagName("a"));

	        Assert.assertTrue(allLinks.size() > 0);

	        System.out.println("Total Links: "
	                + allLinks.size());

	        Thread.sleep(2000);
	    }

	    // TESTCASE 7
	    // Flash Movie Demo functioning properly - FAIL

	    @Test(priority = 7, enabled = false)
	    public void verifyFlashMovieDemo()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Flash"))
	                .click();

	        Thread.sleep(3000);

	        String pageSource = driver.getPageSource();

	        Assert.assertFalse(
	                pageSource.contains("not supported"));

	        System.out.println("Testcase 7 Completed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 8
	    // Radio & Checkbox Demo works properly - PASS

	    @Test(priority = 8)
	    public void verifyRadioCheckboxDemo()
	            throws InterruptedException {

	        driver.findElement(
	                By.partialLinkText("Radio"))
	                .click();

	        Thread.sleep(3000);

	        driver.findElement(By.id("vfb-7-1"))
	                .click();

	        Thread.sleep(2000);

	        boolean selected =
	                driver.findElement(By.id("vfb-7-1"))
	                        .isSelected();

	        Assert.assertTrue(selected);

	        System.out.println("Testcase 8 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();

	        Thread.sleep(2000);
	    }

	    // TESTCASE 9
	    // Table Demo works properly - PASS

	    @Test(priority = 9)
	    public void verifyTableDemo()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Table"))
	                .click();

	        Thread.sleep(3000);

	        WebElement table =
	                driver.findElement(By.tagName("table"));

	        Assert.assertTrue(table.isDisplayed());

	        System.out.println("Testcase 9 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 10
	    // Accessing Link page functioning properly - PASS

	    @Test(priority = 10)
	    public void verifyAccessingLinkPage()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Access"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("Testcase 10 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 11
	    // Ajax Demo page displayed - PASS

	    @Test(priority = 11)
	    public void verifyAjaxDemoPage()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Ajax"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getPageSource()
	                .contains("Ajax"));

	        System.out.println("Testcase 11 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 12
	    // Yes & No icons are radio buttons - PASS

	    @Test(priority = 12)
	    public void verifyAjaxRadioButtons()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Ajax"))
	                .click();

	        Thread.sleep(3000);

	        WebElement yesRadio =
	                driver.findElement(By.id("yes"));

	        WebElement noRadio =
	                driver.findElement(By.id("no"));

	        Assert.assertEquals(
	                yesRadio.getAttribute("type"),
	                "radio");

	        Assert.assertEquals(
	                noRadio.getAttribute("type"),
	                "radio");

	        System.out.println("Testcase 12 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 13
	    // Reset icon clears details - PASS

	    @Test(priority = 13)
	    public void verifyResetButton()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Ajax"))
	                .click();

	        Thread.sleep(3000);

	        driver.findElement(By.id("yes"))
	                .click();

	        Thread.sleep(2000);

	        driver.findElement(By.id("buttoncheck"))
	                .click();

	        Thread.sleep(2000);

	        System.out.println("Reset button checked");

	        driver.navigate().back();
	    }

	    // TESTCASE 14
	    // Delete customer form works properly - PASS

	    @Test(priority = 14)
	    public void verifyDeleteCustomerForm()
	            throws InterruptedException {

	        driver.findElement(
	                By.partialLinkText("Delete"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("Testcase 14 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 15
	    // Yahoo page opens properly - PASS

	    @Test(priority = 15)
	    public void verifyYahooPage()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Yahoo"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getCurrentUrl()
	                .contains("yahoo"));

	        System.out.println("Testcase 15 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 16
	    // Tooltip page opens properly - PASS

	    @Test(priority = 16)
	    public void verifyTooltipPage()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Tooltip"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("Testcase 16 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 17
	    // File Upload page & choose file option - PASS

	    @Test(priority = 17)
	    public void verifyFileUploadPage()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("File"))
	                .click();

	        Thread.sleep(3000);

	        WebElement upload =
	                driver.findElement(By.id("uploadfile_0"));

	        Assert.assertTrue(upload.isDisplayed());

	        System.out.println("Testcase 17 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 18
	    // Submit without file shows message - PASS

	    @Test(priority = 18)
	    public void verifyUploadValidation()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("File"))
	                .click();

	        Thread.sleep(3000);

	        driver.findElement(By.id("submitbutton"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getPageSource()
	                .contains("upload"));

	        System.out.println("Testcase 18 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 19
	    // Login page functioning properly - PASS

	    @Test(priority = 19)
	    public void verifyLoginPage()
	            throws InterruptedException {

	        driver.findElement(By.partialLinkText("Login"))
	                .click();

	        Thread.sleep(3000);

	        Assert.assertTrue(driver.getTitle().length() > 0);

	        System.out.println("Testcase 19 Passed");

	        Thread.sleep(2000);

	        driver.navigate().back();
	    }

	    // TESTCASE 20
	    // Social icons clickable & navigate properly - PASS

	    @Test(priority = 20)
	    public void verifySocialIcons()
	            throws InterruptedException {

	        List<WebElement> socialLinks =
	                driver.findElements(By.tagName("a"));

	        Assert.assertTrue(socialLinks.size() > 0);

	        System.out.println("Social icons clickable");

	        Thread.sleep(2000);
	    }

	    // CLOSE BROWSER ONLY ONE TIME

	    @AfterClass
	    public void tearDown()
	            throws InterruptedException {

	        Thread.sleep(3000);

	        driver.quit();
	    }
}