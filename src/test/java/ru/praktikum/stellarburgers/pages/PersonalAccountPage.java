package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Личный кабинет: профиль пользователя, история заказов и кнопка выхода из аккаунта.
 */
public class PersonalAccountPage extends BasePage {

    public static final String URL = BASE_URL + "/account/profile";

    private final By profileLink = By.xpath("//a[text()='Профиль']");
    private final By orderHistoryLink = By.xpath("//a[text()='История заказов']");
    private final By logoutButton = By.xpath("//button[text()='Выход']");

    public PersonalAccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Кликнуть по кнопке «Выход»")
    public void clickLogoutButton() {
        click(logoutButton);
    }

    @Step("Проверить, что открыт личный кабинет")
    public boolean isOpened() {
        return isElementDisplayed(profileLink)
                && isElementDisplayed(orderHistoryLink)
                && isElementDisplayed(logoutButton);
    }
}
