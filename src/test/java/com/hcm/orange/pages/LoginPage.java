package com.hcm.orange.pages;

import com.hcm.orange.Base.BasePage;
import com.hcm.orange.utils.ConfigUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(css = "[name='username']")
    private WebElement userName;

    @FindBy(css = "[name='password']")
    private WebElement passwordInput;

    @FindBy(css = "[type='submit']")
    private WebElement submitButton;



    public DashboardPage login(String userNmae, String password){
        userName.sendKeys(userNmae);
        passwordInput.sendKeys(password);
        submitButton.click();
        return new DashboardPage(driver);
    }

    public LoginPage load(){
        driver.get(ConfigUtils.getInstance().getBaseUrl());
        return this;
    }
}
