package com.hcm.orange.pages;

import com.hcm.orange.Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePage {

    @FindBy(xpath = "//span[contains(.,'Records Found')]")
    private WebElement recordsFound;

    @FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--secondary']")
    private WebElement addButton;

    @FindBy(xpath = "//label[normalize-space()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")
    private WebElement usernameSearchInput;

    @FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    private WebElement searchButton;

    @FindBy(css = "[class=\"oxd-button oxd-button--medium oxd-button--ghost\"]")
    private WebElement resetButton;

    @FindBy(xpath = "//button[.//i[contains(@class,'bi-trash')]]")
    private WebElement deleteButton;

    @FindBy(css = "[class=\"oxd-button oxd-button--medium oxd-button--label-danger orangehrm-button-margin\"]")
    private WebElement confirmDeleteButton;

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public int getRecordsCount() {

        String text = recordsFound.getText();

        String number = text.replaceAll("[^0-9]", "");

        return Integer.parseInt(number);
    }

    public AddUserPage clickAdd() {

        addButton.click();

        return new AddUserPage(driver);
    }

    public void searchUser(String username) {

        usernameSearchInput.clear();

        usernameSearchInput.sendKeys(username);

        searchButton.click();
    }
    public void clearSearchInputUser(){
        resetButton.click();
    }

    public void deleteUser() {

        deleteButton.click();

        confirmDeleteButton.click();
    }

    public boolean isUserDisplayed(String username) {

        return driver.findElement(
                By.xpath("//div[@role='row']//div[text()='" + username + "']")
        ).isDisplayed();
    }

}
