package SEO;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SeoPage1 {
	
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
    public void verifySEOClickNoPage() {

        driver.findElement(By.linkText("SEO")).click();

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("guru99"));

        System.out.println("TC01 Failes - SEO does not open new page ");
    }

    // ================= TC02 =================
    @Test(priority = 2)
    public void verifyPage1Navigation() throws Exception {

        parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Page-1")).click();

        Thread.sleep(2000);

        switchWindow(parentWindow);

        Assert.assertTrue(driver.getCurrentUrl().contains("page-1"));

        System.out.println("TC02 Passed - Page-1 opened");
    }

    // ================= TC03 =================
    @Test(priority = 3)
    public void verifyUpperMenuLinks() throws Exception {

        driver.navigate().to("https://demo.guru99.com/");

        Thread.sleep(2000);

        driver.findElement(By.xpath("//span[text()='Testing']")).click();
        driver.navigate().back();

        driver.findElement(By.xpath("//span[text()='SAP']")).click();
        driver.navigate().back();

        driver.findElement(By.xpath("//span[text()='Web']")).click();
        driver.navigate().back();

        Assert.assertTrue(driver.getTitle().length() > 0);

        System.out.println("TC03 Failed - Menu links clicked (no page change expected)");
    }

    // ================= TC04 =================
    @Test(priority = 4)
    public void verifySEOPageNavigation() throws Exception {

        driver.navigate().to("https://demo.guru99.com/seo/page-1.html");

        Thread.sleep(2000);

        // Page-2
        driver.navigate().to("https://demo.guru99.com/seo/page-2.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("page-2"));

        // Page-3
        driver.navigate().to("https://demo.guru99.com/seo/page-3.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("page-3"));

        // Page-4
        driver.navigate().to("https://demo.guru99.com/seo/page-4.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("page-4"));

        // Page-5
        driver.navigate().to("https://demo.guru99.com/seo/page-5.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("page-5"));

        // Page-6
        driver.navigate().to("https://demo.guru99.com/seo/page-6.html");
        Assert.assertTrue(driver.getCurrentUrl().contains("page-6"));

        System.out.println("TC04 Passed - All SEO pages verified");
    }

    // ================= WINDOW HANDLING =================
    public void switchWindow(String parent) {

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {

            if (!win.equals(parent)) {
                driver.switchTo().window(win);
                break;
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
