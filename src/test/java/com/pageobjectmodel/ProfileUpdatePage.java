package com.pageobjectmodel;

//import com.Base_Class;
import com.interfaceelements.ProfileUpdateInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfileUpdatePage extends com.base.Base_Class implements ProfileUpdateInterfaceElements {

    @FindBy(xpath = profile_xpath)
    private static WebElement profile;
    // @FindBy(css = "div.crossIcon chatBot chatBot-ic-cross")
    //private static WebElement exp;
    // @FindBy(xpath="//span[text()='In India']")
    // private static WebElement fresher;
   // @FindBy(xpath=resume_xpath)


    public ProfileUpdatePage() {
        PageFactory.initElements(driver, this);
    }

        //waitForAlert();
        //String  alertMessage= getAlertMessage();
        //  System.out.println("Alert message:" +alertMessage);
        // acceptAlert();
        // System.out.println("Displayed:"+exp.isDisplayed());
        // List<WebElement> elements =
        //       driver.findElements(By.xpath("//span[text()='Experienced']"));
        // System.out.println("Elements found: " + elements.size());

        // for (WebElement ele : elements) {
        //System.out.println("Displayed: " + ele.isDisplayed());
        //System.out.println("Enabled: " + ele.isEnabled());
        //System.out.println("HTML: " + ele.getAttribute("outerHTML"));
        // navigateToProfileUpdate();
        // switchToNewWindow();
    //    System.out.println("Current url:" + driver.getCurrentUrl());


        // waitForElementClickable(profile);
        //selectExperienced(profile);
        public static void getProfile() {
            waitForElementVisible(ProfileUpdatePage.profile);
            elementClick( ProfileUpdatePage.profile);
        }
        }


