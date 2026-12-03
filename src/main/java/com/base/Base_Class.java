package com.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Set;

import static org.junit.Assert.fail;

public class Base_Class {

    public static WebDriver driver;
   public static ExtentReports extentReports;
    public static File file;

    protected static WebDriver launchBrowser(String browserName) {

            try {
                if (browserName.equalsIgnoreCase("chrome")) {
                    driver = new ChromeDriver();
                } else if (browserName.equalsIgnoreCase("firefox")) {
                    driver = new FirefoxDriver();
                }
                if (browserName.equalsIgnoreCase("edge")) {
                    driver = new EdgeDriver();
                }
            } catch (Exception e) {
                fail("Error: OCCURE DURING BROWSER LAUNCH");
            }
            driver.manage().window().maximize();
            return driver;
        }

        protected static void launchUrl(String url) {
            try {
                driver.get(url);
            } catch (Exception e) {
                fail("ERROR:  OCCURE DURING  URL LAUNCH ");
            }
        }

        public static void passInput(WebElement element, String value) {
            //try {
            element.clear();
            element.sendKeys(value);
        } //catch (Exception e) {
        //fail("ERROR WHILE TYPING TEXT->" +e.getMessage());
        //}

        protected static void elementClick(WebElement element) {
            try {
                element.click();
            } catch (Exception e) {
                fail("ERROR:  OCCURE DURING  URL LAUNCH ");
            }
        }
        protected static void scrollToElement(WebElement element){
            try{
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",element);
            } catch (Exception e) {
                fail("Error while scrolling ->" +e.getMessage());
            }
        }
        public static void jsClick(WebElement element){
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            } catch (Exception e) {
                Assert.fail("Error while JS click-> " +e.getMessage());
            }
        }

    public void selectExperienced(WebElement element) {
        try {
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();

            System.out.println("Experienced selected successfully");

        } catch (Exception e) {
            Assert.fail("Experienced selection failed: " + e.getMessage());
        }
    }
    public static void navigateToProfileUpdate() {
        try {
            driver.navigate().to("https://www.naukri.com/mnjuser/profile");
} catch (Exception e) {
            e.printStackTrace();
        }
        }
        protected static void enterText(WebElement element, String value) {
            try {
                element.clear();
                element.sendKeys(value);
            } catch (Exception e) {
                fail("ERROR:  OCCURE DURING  URL LAUNCH");
            }
        }
    public static void fileupload() throws AWTException {
        Robot robot = new Robot();
        robot.delay(2000);
        StringSelection ss = new StringSelection("\u202AC:\\Users\\hp\\Desktop\\Kavya resume 1.docx");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyPress(KeyEvent.VK_ENTER);
    }
        // get text
        protected static String getText(WebElement element) {
            try {
                return element.getText();
            } catch (Exception e) {
                fail("ERROR: OCCURE DURING URL LAUNCH");
            }
            return null;
        }

        public static void waitForElementClickable(WebElement element) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
        }
        // wait fr the element visible
        public static void waitForElementVisible(WebElement element){
            WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(60));
            wait1.until(ExpectedConditions.visibilityOf(element));
        }
        //wait for popup
    public   static void closepopup(WebElement element) {
        try{
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(60));
         wait2.until(ExpectedConditions.visibilityOf(element));
         element.click();
    } catch (Exception e) {
            System.out.println("Popup close failed:" +e.getMessage());
        }
    }
    // wait for iframe and switch to it
    public static void iframeswitch(WebElement element) {
        WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait4.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("dynamic-form-iframe")));
    }
    public static  void defaultframe(){
        driver.switchTo().defaultContent();
    }
        // wait for alert
        public static void waitForAlert(){
            WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
            wait1.until(ExpectedConditions.alertIsPresent());
        }
        // accept alert click OK
        public static void acceptAlert(){
            Alert alert= driver.switchTo().alert();
            alert.accept();
        }
        // get alert message
        public static String getAlertMessage() {
            waitForAlert();
            Alert alert = driver.switchTo().alert();
            return alert.getText();
        }
        public  static void switchToNewWindow() {
            String parentWindow = driver.getWindowHandle();

            Set<String> allWindows = driver.getWindowHandles();

            for (String window : allWindows) {

                if (!window.equals(parentWindow)) {

                    driver.switchTo().window(window);
                    System.out.println("Current url:"+driver.getCurrentUrl());


                    break;
                }
            }
        }
        public static void validation(WebElement element, String expectedTitle){
        try{
            String actualTitle=element.getText();
            Assert.assertEquals(actualTitle,expectedTitle);
            System.out.println("Title validation passed");
        } catch (Exception e) {
            fail("Title validation failed:" +e.getMessage());
        }
            }

        // extent report
    public static void extentReportStart(String location) {
        extentReports = new ExtentReports();
        file = new File(location);
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(Base_Class.file);
        Base_Class.extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
    }
    public static void extentReportTerDown(String location) throws IOException {
        extentReports.flush();
        file = new File(location);
        Desktop.getDesktop().browse((file).toURI());
    }
        // take screenshots
        public String takeScreenshot(String filename) throws IOException {
            TakesScreenshot ts=  (TakesScreenshot) driver;
            String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File scrfile= ts.getScreenshotAs(OutputType.FILE);

            File destfile= new File("Screenshots\\.png"+ "-"+ timestamp + ".png");
            FileHandler.copy(scrfile,destfile);
            return destfile.getAbsolutePath();
        }
        public static  void browserTermination() {
            try {
                driver.quit();
            } catch (Exception e) {
                fail("ERROR:  OCCURE DURING  URL LAUNCH ");
            }
        }
    }

