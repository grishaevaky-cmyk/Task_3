package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.stellarburgers.api.User;
import ru.praktikum.stellarburgers.api.UserClient;
import ru.praktikum.stellarburgers.api.UserGenerator;
import ru.praktikum.stellarburgers.pages.MainPage;
import ru.praktikum.stellarburgers.pages.PersonalAccountPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Переход в личный кабинет")
public class PersonalAccountTest extends BaseTest {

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
    @DisplayName("Клик по кнопке «Личный кабинет» открывает личный кабинет авторизованного пользователя")
    @Description("Авторизованный пользователь по клику на «Личный кабинет» попадает в профиль")
    public void clickOnPersonalAccountOpensPersonalAccountPage() {
        loginAs(user);

        new MainPage(driver).clickPersonalAccountHeaderLink();

        assertTrue("По клику на «Личный кабинет» должен открыться личный кабинет",
                new PersonalAccountPage(driver).isOpened());
    }
}
