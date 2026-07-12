package com.hcm.orange.pages;

import com.hcm.orange.Base.BasePage;
import com.hcm.orange.objects.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddUserPage extends BasePage {

    // =========================
    // Locators
    // =========================

    @FindBy(xpath = "//label[normalize-space()='User Role']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
    private WebElement userRoleDropdown;

    @FindBy(css = "input[placeholder='Type for hints...']")
    private WebElement employeeNameInput;

    @FindBy(xpath = "//label[normalize-space()='Status']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement usernameInput;

    @FindBy(xpath = "//label[normalize-space()='Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement passwordInput;

    @FindBy(xpath = "//label[normalize-space()='Confirm Password']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    public AddUserPage(WebDriver driver) {
        super(driver);
    }

    // =========================
    // Private Helper
    // =========================

    private void selectFromDropdown(WebElement dropdown, String value) {

        dropdown.click();

        driver.findElement(
                By.xpath("//div[@role='option']//span[normalize-space()='" + value + "']")
        ).click();
    }

    // =========================
    // Actions
    // =========================

    public void selectUserRole(String role) {

        selectFromDropdown(userRoleDropdown, role);

    }

    public void enterEmployeeName(String employeeName) {

        employeeNameInput.sendKeys(employeeName);

        driver.findElement(
                By.xpath("//div[@role='option']//span[normalize-space()='" + employeeName + "']")
        ).click();
    }

    public void selectStatus(String status) {

        selectFromDropdown(statusDropdown, status);

    }

    public void enterUsername(String username) {

        usernameInput.sendKeys(username);

    }

    public void enterPassword(String password) {

        passwordInput.sendKeys(password);

    }

    public void enterConfirmPassword(String password) {

        confirmPasswordInput.sendKeys(password);

    }

    public AdminPage clickSave() {

        saveButton.click();

        return new AdminPage(driver);
    }

    // =========================
    // Business Method
    // =========================

    public AdminPage addUser(User user) {

        selectUserRole(user.getRole());

        enterEmployeeName(user.getEmployeeName());

        selectStatus(user.getStatus());

        enterUsername(user.getUsername());

        enterPassword(user.getPassword());

        enterConfirmPassword(user.getPassword());

        return clickSave();
    }

}