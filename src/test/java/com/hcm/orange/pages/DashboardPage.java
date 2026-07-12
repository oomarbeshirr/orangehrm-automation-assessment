package com.hcm.orange.pages;
import com.hcm.orange.Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

        @FindBy(css = "[href*='admin']")
        private WebElement adminTab;

        public DashboardPage(WebDriver driver) {
            super(driver);
        }

        public AdminPage goToAdmin() {

            adminTab.click();

            return new AdminPage(driver);
        }

    }

