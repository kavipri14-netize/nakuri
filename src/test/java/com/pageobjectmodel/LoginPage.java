package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage  extends Base_Class implements LoginPageInterfaceElements {
@FindBy(id=username_id)
    private static WebElement username;
@FindBy(id =password_id)
  private static WebElement password;
@FindBy(xpath=login_xpath)
private static WebElement login;
@FindBy(xpath=title_xpath)
private static WebElement title;

    public LoginPage() {
        PageFactory.initElements(driver,this);
    }
    public static void getUsername(String user) {
       waitForElementVisible(username);
        passInput(username,user);
    }
    public static void getPassword(String pass) {
        waitForElementVisible(password);
        passInput(password,pass);
    }
    public static void getLogin() {
        waitForElementVisible(login);
        elementClick(login);
    }
    public static void getTitle(String home) {
        waitForElementVisible(title);
        validation(title,home);
    }
}



