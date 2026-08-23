package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница входа в аккаунт с формой авторизации и ссылками на регистрацию и восстановление пароля.
 */
public class LoginPage extends BasePage {

    public static final String URL = BASE_URL + "/login";

    private final By pageTitle = By.xpath("//h2[text()='Вход']");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By restorePasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу входа")
    public LoginPage open() {
        openPage(URL);
        waitForVisibility(loginButton);
        return this;
    }

    @Step("Войти в аккаунт с email {email}")
    public void login(String email, String password) {
        typeInto(emailInput, email);
        typeInto(passwordInput, password);
        click(loginButton);
    }

    @Step("Кликнуть по ссылке «Зарегистрироваться»")
    public void clickRegisterLink() {
        click(registerLink);
    }

    @Step("Кликнуть по ссылке «Восстановить пароль»")
    public void clickRestorePasswordLink() {
        click(restorePasswordLink);
    }

    @Step("Проверить, что открыта страница входа")
    public boolean isOpened() {
        return isElementDisplayed(pageTitle) && isElementDisplayed(loginButton);
    }
}
