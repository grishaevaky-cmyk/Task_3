package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import ru.praktikum.stellarburgers.api.User;
import ru.praktikum.stellarburgers.api.UserClient;
import ru.praktikum.stellarburgers.api.UserGenerator;
import ru.praktikum.stellarburgers.pages.LoginPage;
import ru.praktikum.stellarburgers.pages.RegistrationPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Регистрация пользователя")
public class RegistrationTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User createdUser;

    @After
    public void deleteCreatedUser() {
        if (createdUser != null) {
            userClient.deleteIfExists(createdUser);
        }
    }

    @Test
    @DisplayName("Регистрация с валидными данными открывает страницу входа")
    @Description("После успешной регистрации пользователь перенаправляется на форму входа")
    public void registrationWithValidDataOpensLoginPage() {
        createdUser = UserGenerator.randomUser();

        new RegistrationPage(driver)
                .open()
                .register(createdUser.getName(), createdUser.getEmail(), createdUser.getPassword());

        assertTrue("После успешной регистрации должна открыться страница входа",
                new LoginPage(driver).isOpened());
    }

    @Test
    @DisplayName("Регистрация с паролем короче шести символов показывает ошибку")
    @Description("Минимальная длина пароля — шесть символов, для более короткого пароля выводится ошибка «Некорректный пароль»")
    public void registrationWithShortPasswordShowsIncorrectPasswordError() {
        User userWithShortPassword = UserGenerator.userWithShortPassword();

        RegistrationPage registrationPage = new RegistrationPage(driver).open();
        registrationPage.register(
                userWithShortPassword.getName(),
                userWithShortPassword.getEmail(),
                userWithShortPassword.getPassword());

        assertTrue("Для пароля короче шести символов должна отображаться ошибка «Некорректный пароль»",
                registrationPage.isIncorrectPasswordErrorDisplayed());
    }
}
