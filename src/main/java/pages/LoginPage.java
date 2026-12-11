package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    private static final By emailField = By.xpath(".//div[label[text()='Email']]/input");
    private static final By passwordField = By.xpath(".//input[@type='password']");
    private static final By loginButton = By.xpath(".//button[text()='Войти']");
    private static final By registerLink = By.xpath(".//a[text()='Зарегистрироваться']");
    private static final By recoveryPasswordLink = By.xpath(".//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ввод email и пароль для входа в аккаунт")

    public void fillingLoginFields(String email, String password) {

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(emailField));
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке 'Войти'")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Клик по ссылке 'Зарегистрироваться'")
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    @Step("Клик по ссылке 'Восстановить пароль'")
    public void clickRecoveryPasswordLink() {
        driver.findElement(recoveryPasswordLink).click();
    }

    @Step("Проверка отображения кнопки 'Войти'")
    public boolean displayLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(loginButton));
        return driver.findElement(loginButton).isDisplayed();
    }
}
