package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.stellarburgers.api.User;
import ru.praktikum.stellarburgers.api.UserClient;
import ru.praktikum.stellarburgers.api.UserGenerator;
import ru.praktikum.stellarburgers.pages.LoginPage;
import ru.praktikum.stellarburgers.pages.MainPage;
import ru.praktikum.stellarburgers.pages.PersonalAccountPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Выход из аккаунта")
public class LogoutTest extends BaseTest {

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
    @DisplayName("Клик по кнопке «Выйти» в личном кабинете разлогинивает пользователя")
    @Description("После выхода из аккаунта открывается форма входа")
    public void clickOnLogoutButtonOpensLoginPage() {
        loginAs(user);
        new MainPage(driver).clickPersonalAccountHeaderLink();

        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.isOpened();
        personalAccountPage.clickLogoutButton();

        assertTrue("После выхода из аккаунта должна открыться страница входа",
                new LoginPage(driver).isOpened());
    }
}
