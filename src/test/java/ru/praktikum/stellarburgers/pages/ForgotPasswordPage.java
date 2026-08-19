package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница восстановления пароля с формой отправки письма и ссылкой на вход.
 */
public class ForgotPasswordPage extends BasePage {

    public static final String URL = BASE_URL + "/forgot-password";

    private final By pageTitle = By.xpath("//h2[text()='Восстановление пароля']");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By restoreButton = By.xpath("//button[text()='Восстановить']");
    private final By loginLink = By.xpath("//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        openPage(URL);
        waitForVisibility(restoreButton);
        return this;
    }

    @Step("Ввести email {email} для восстановления пароля")
    public void setEmail(String email) {
        typeInto(emailInput, email);
    }

    @Step("Кликнуть по ссылке «Войти» на форме восстановления пароля")
    public void clickLoginLink() {
        click(loginLink);
    }

    @Step("Проверить, что открыта страница восстановления пароля")
    public boolean isOpened() {
        return isElementDisplayed(pageTitle) && isElementDisplayed(restoreButton);
    }
}
