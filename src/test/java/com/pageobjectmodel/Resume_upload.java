package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.ResumeupdateInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;

//import static com.Base_Class.driver;
//import static com.interfaceelements.ResumeupdateInterfaceElements.res_xpath;
import static com.interfaceelements.ResumeupdateInterfaceElements.upd_xpath;

public class Resume_upload extends com.base.Base_Class implements ResumeupdateInterfaceElements {
    @FindBy(xpath = upd_xpath)
    private static WebElement update;
  //  @FindBy(xpath = res_xpath)
   // private static WebElement resu;

    public Resume_upload() {
        PageFactory.initElements(driver, this);
    }

    //iframeswitch(update);
    //try {
    //  fileupload();
    // } catch (AWTException e) {
    //   throw new RuntimeException(e);

    public  static void getRes() {
      //  waitForElementVisible(resu);
       // elementClick(resu);
        //System.out.println(resu.isDisplayed());
        scrollToElement(update);
        waitForElementVisible(update);
        jsClick(update);
        elementClick(update);
    }
}

        // defaultframe();


