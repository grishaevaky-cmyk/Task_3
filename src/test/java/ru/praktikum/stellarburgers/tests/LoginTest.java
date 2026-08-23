package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.stellarburgers.api.User;
import ru.praktikum.stellarburgers.api.UserClient;
import ru.praktikum.stellarburgers.api.UserGenerator;
import ru.praktikum.stellarburgers.pages.ForgotPasswordPage;
import ru.praktikum.stellarburgers.pages.LoginPage;
import ru.praktikum.stellarburgers.pages.MainPage;
import ru.praktikum.stellarburgers.pages.RegistrationPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Вход в аккаунт")
public class LoginTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User user;
    private String accessToken;

    @Before
    public void createUserViaApi() {
        user = UserGenerator.randomUser();
        accessToken = userClient.createAndGetAccessToken(user);
    }

    @After
    public void deleteUserViaApi() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной странице")
    @Description("После входа на главной странице появляется кнопка «Оформить заказ», доступная только авторизованному пользователю")
    public void loginByLoginToAccountButtonOnMainPage() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.clickLoginToAccountButton();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertTrue("После входа по кнопке «Войти в аккаунт» пользователь должен быть авторизован",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход по кнопке «Личный кабинет» в шапке сайта")
    public void loginByPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.clickPersonalAccountHeaderLink();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertTrue("После входа по кнопке «Личный кабинет» пользователь должен быть авторизован",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход по ссылке «Войти» на форме регистрации")
    public void loginByLinkOnRegistrationForm() {
        new RegistrationPage(driver).open().clickLoginLink();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertTrue("После входа со страницы регистрации пользователь должен быть авторизован",
                new MainPage(driver).isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход по ссылке «Войти» на форме восстановления пароля")
    public void loginByLinkOnForgotPasswordForm() {
        new ForgotPasswordPage(driver).open().clickLoginLink();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertTrue("После входа со страницы восстановления пароля пользователь должен быть авторизован",
                new MainPage(driver).isPlaceOrderButtonDisplayed());
    }
}
