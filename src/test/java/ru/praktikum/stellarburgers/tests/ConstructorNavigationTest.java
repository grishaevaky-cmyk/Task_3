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

@DisplayName("Переход из личного кабинета в конструктор")
public class ConstructorNavigationTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User user;
    private String accessToken;

    @Before
    public void createUserViaApiAndOpenPersonalAccount() {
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
    @DisplayName("Клик по кнопке «Конструктор» возвращает из личного кабинета на главную страницу")
    @Description("Из личного кабинета пользователь попадает в конструктор бургера по кнопке «Конструктор» в шапке сайта")
    public void clickOnConstructorLinkOpensConstructor() {
        PersonalAccountPage personalAccountPage = openPersonalAccount();

        personalAccountPage.clickConstructorHeaderLink();

        assertTrue("По клику на «Конструктор» должна открыться главная страница с конструктором",
                new MainPage(driver).isOpened());
    }

    @Test
    @DisplayName("Клик по логотипу возвращает из личного кабинета на главную страницу")
    @Description("Из личного кабинета пользователь попадает в конструктор бургера по клику на логотип Stellar Burgers")
    public void clickOnLogoOpensConstructor() {
        PersonalAccountPage personalAccountPage = openPersonalAccount();

        personalAccountPage.clickStellarBurgersLogo();

        assertTrue("По клику на логотип должна открыться главная страница с конструктором",
                new MainPage(driver).isOpened());
    }

    private PersonalAccountPage openPersonalAccount() {
        loginAs(user);
        new MainPage(driver).clickPersonalAccountHeaderLink();
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(driver);
        personalAccountPage.isOpened();
        return personalAccountPage;
    }
}
