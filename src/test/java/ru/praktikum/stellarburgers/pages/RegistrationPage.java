package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница регистрации с формой создания нового пользователя и ссылкой на вход.
 */
public class RegistrationPage extends BasePage {

    public static final String URL = BASE_URL + "/register";

    private final By pageTitle = By.xpath("//h2[text()='Регистрация']");
    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By incorrectPasswordError = By.xpath("//p[contains(@class,'input__error') and text()='Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу регистрации")
    public RegistrationPage open() {
        openPage(URL);
        waitForVisibility(registerButton);
        return this;
    }

    @Step("Зарегистрировать пользователя с именем {name} и email {email}")
    public void register(String name, String email, String password) {
        typeInto(nameInput, name);
        typeInto(emailInput, email);
        typeInto(passwordInput, password);
        click(registerButton);
    }

    @Step("Кликнуть по ссылке «Войти» на форме регистрации")
    public void clickLoginLink() {
        click(loginLink);
    }

    @Step("Проверить, что отображается ошибка «Некорректный пароль»")
    public boolean isIncorrectPasswordErrorDisplayed() {
        return isElementDisplayed(incorrectPasswordError);
    }

    @Step("Проверить, что открыта страница регистрации")
    public boolean isOpened() {
        return isElementDisplayed(pageTitle) && isElementDisplayed(registerButton);
    }
}
