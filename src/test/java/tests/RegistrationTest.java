package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.UserModel;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;

import static api.User.loginUser;
import static data.TestData.*;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Successful registration")
    @Description("If the name, email, and password fields are filled with valid values, the user can register")

    public void testSuccessfulRegistration() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();

        registrationPage.fillingRegistrationForm(NAME, EMAIL, PASSWORD);
        registrationPage.clickRegisterButton();

        assertTrue(loginPage.displayLoginButton());

        UserModel user = new UserModel(EMAIL, PASSWORD);
        accessToken = loginUser(user)
                .then()
                .extract().path("accessToken");
    }

    @Test
    @DisplayName("Registration with a short invalid password")
    @Description("If the password length is less than 6 characters, an error message appears")

    public void testRegistrationWithShortInvalidPassword() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);


        mainPage.openPage();
        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();

        registrationPage.fillingRegistrationForm(NAME, EMAIL, WRONG_SHORT_PASSWORD);
        registrationPage.clickRegisterButton();

        assertTrue(registrationPage.displayIncorrectPasswordError());

    }
}
