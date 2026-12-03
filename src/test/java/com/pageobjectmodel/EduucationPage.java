package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.EducationInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class EduucationPage  extends Base_Class implements EducationInterfaceElements {
    @FindBy(xpath =xpath_edu)
    private static WebElement education;


    public EduucationPage() {
        PageFactory.initElements(driver, this);
    }

    public static void getEducation() {
        waitForElementClickable(education);
        elementClick(education);
    }
}
