package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.UserModel;
import org.junit.Before;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.PasswordRecoveryPage;
import pages.RegistrationPage;

import static api.User.createUser;
import static data.TestData.*;
import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Before

    public void testCreateUser() {
        UserModel user = new UserModel(NAME, EMAIL, PASSWORD);
        accessToken = createUser(user)
                .then()
                .extract().path("accessToken");

    }

    @Test
    @DisplayName("Login via click 'Войти в аккаунт' button on the main page")
    @Description("Logging in to the account by clicking the 'Войти в аккаунт' button on the main page")

    public void testLoginAccountButtonMainPage() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();

        loginPage.fillingLoginFields(EMAIL, PASSWORD);
        loginPage.clickLoginButton();

        assertTrue(mainPage.displayOrderPlacementButton());
    }

    @Test
    @DisplayName("Login via click the 'Личный Кабинет' button on the main page")
    @Description("Click the 'Личный Кабинет' button, can log in to account")

    public void testLoginPersonalAccountButton() {

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.openPage();
        mainPage.clickLoginPersonalAccountButton();

        loginPage.fillingLoginFields(EMAIL, PASSWORD);
        loginPage.clickLoginButton();

        assertTrue(mainPage.displayOrderPlacementButton());

    }

    @Test
    @DisplayName("Log in user the 'Войти' link in the registration form")
    @Description("User can log in to profile using the link in the registration form")

    public void testLoginLinkRegistrationForm() {

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegistrationPage registrationPage = new RegistrationPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();
        loginPage.clickRegisterLink();
        registrationPage.clickLoginLink();

        loginPage.fillingLoginFields(EMAIL, PASSWORD);
        loginPage.clickLoginButton();

        assertTrue(mainPage.displayOrderPlacementButton());

    }

    @Test
    @DisplayName("Log in user the 'Восстановить пароль' link in the button 'Личный кабинет'")
    @Description("Log in via the 'Войти' link in the password recovery form")

    public void testLoginLinkPasswordRecovery() {

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        PasswordRecoveryPage passwordRecoveryPage = new PasswordRecoveryPage(driver);

        mainPage.openPage();
        mainPage.clickLoginAccountButton();
        loginPage.clickRecoveryPasswordLink();
        passwordRecoveryPage.clickLoginLink();

        loginPage.fillingLoginFields(EMAIL, PASSWORD);
        loginPage.clickLoginButton();

        assertTrue(mainPage.displayOrderPlacementButton());
    }

}