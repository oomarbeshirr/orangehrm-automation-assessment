package com.hcm.orange.testcases;
import com.hcm.orange.Base.BaseTest;
import com.hcm.orange.objects.User;
import com.hcm.orange.pages.AddUserPage;
import com.hcm.orange.pages.AdminPage;
import com.hcm.orange.pages.DashboardPage;
import com.hcm.orange.pages.LoginPage;
import com.hcm.orange.utils.ConfigUtils;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest {

        @Test
        public void shouldBeAbleToAddAndDeleteUser(){

            // Arrange
            User user = new User(
                    "Admin",
                    "James Butler",
                    "Enabled",
                    "OmarrrrrrrrrRRrr",
                    "Password@123"
            );

            LoginPage loginPage = new LoginPage(driver);
            loginPage.load();

            DashboardPage dashboardPage =
                    loginPage.login(ConfigUtils.getInstance().getuserName(), ConfigUtils.getInstance().getPassword());


            AdminPage adminPage = dashboardPage.goToAdmin();

            int recordsBefore = adminPage.getRecordsCount();

            // Act - Add User
            AddUserPage addUserPage = adminPage.clickAdd();
            adminPage = addUserPage.addUser(user);

            // Assert - Records increased
            int recordsAfterAdd = adminPage.getRecordsCount();

            Assert.assertEquals(
                    recordsAfterAdd,
                    recordsBefore + 1,
                    "Records count should increase by one after adding a user."
            );

            // Act - Search User
            adminPage.searchUser(user.getUsername());

            // Assert - User is displayed
            Assert.assertTrue(
                    adminPage.isUserDisplayed(user.getUsername()),
                    "The newly created user should appear in the search results."
            );

            // Act - Delete User
            adminPage.deleteUser();



            // Assert - Records decreased
            adminPage.clearSearchInputUser();
            int recordsAfterDelete = adminPage.getRecordsCount();

            Assert.assertEquals(
                    recordsAfterDelete,
                    recordsBefore,
                    "Records count should return to the original value after deleting the user."
            );
        }
    }
