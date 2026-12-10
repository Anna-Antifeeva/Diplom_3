package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    private static final By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private static final By loginPersonalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private static final By orderPlacementButton = By.xpath(".//button[text()='Оформить заказ']");

    private static final By bunsTab = By.xpath(".//span[text()='Булки']/parent::div");
    private static final By saucesTab = By.xpath(".//span[text()='Соусы']/parent::div");
    private static final By fillingsTab = By.xpath(".//span[text()='Начинки']/parent::div");

    private static final By activeDesignerTab = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]/span");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открытие главной страницы")
    public void openPage() {
        driver.get("https://qa-stellarburgers.education-services.ru/");
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    @Step("Клик по кнопке 'Личный кабинет'")
    public void clickLoginPersonalAccountButton() {
        driver.findElement(loginPersonalAccountButton).click();
    }

    @Step("Проверка отображения кнопки 'Оформить заказ'")
    public boolean displayOrderPlacementButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(orderPlacementButton));
        return driver.findElement(orderPlacementButton).isDisplayed();
    }

    @Step("Клик по вкладке 'Булки'")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Клик по вкладке 'Соусы'")
    public void clickSaucesTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Клик по вкладке 'Начинки'")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    @Step("Получение названия активной вкладки")
    public String getActiveDesignerTab() {
        return driver.findElement(activeDesignerTab).getText();
    }
}

