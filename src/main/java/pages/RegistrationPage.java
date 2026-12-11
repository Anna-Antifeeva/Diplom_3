package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {
    private WebDriver driver;

    private static final By nameField = By.xpath(".//div[label[text()='Имя']]/input");
    private static final By emailField = By.xpath(".//div[label[text()='Email']]/input");
    private static final By passwordField = By.xpath(".//input[@type='password']");
    private static final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private static final By loginLink = By.xpath(".//a[text()='Войти']");
    private static final By incorrectPasswordError = By.xpath(".//p[text()='Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Заполнение полей для регистрации")

    public void fillingRegistrationForm(String name, String email, String password) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")

    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Клик по ссылке 'Войти'")

    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Проверка отображения ошибки 'Некорректный пароль'")

    public boolean displayIncorrectPasswordError() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(incorrectPasswordError));
        return driver.findElement(incorrectPasswordError).isDisplayed();
    }
}
