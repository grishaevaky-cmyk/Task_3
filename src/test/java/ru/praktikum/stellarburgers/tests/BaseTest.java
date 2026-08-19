package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.junit.After;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ru.praktikum.stellarburgers.api.User;
import ru.praktikum.stellarburgers.driver.WebDriverFactory;
import ru.praktikum.stellarburgers.pages.LoginPage;
import ru.praktikum.stellarburgers.pages.MainPage;

/**
 * Базовый класс тестов: запускает и закрывает браузер.
 * Каждый тест выполняется в Google Chrome и в Яндекс.Браузере.
 */
@RunWith(Parameterized.class)
public abstract class BaseTest {

    @Parameterized.Parameter
    public String browserName;

    protected WebDriver driver;

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Object[][] browsers() {
        return new Object[][]{
                {WebDriverFactory.CHROME},
                {WebDriverFactory.YANDEX}
        };
    }

    @Before
    public void startBrowser() {
        Allure.parameter("Браузер", browserName);
        driver = WebDriverFactory.create(browserName);
    }

    @After
    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Предусловие для тестов, которым нужен авторизованный пользователь.
     */
    @Step("Авторизоваться на сайте под пользователем {user.email}")
    protected void loginAs(User user) {
        new LoginPage(driver)
                .open()
                .login(user.getEmail(), user.getPassword());
        new MainPage(driver).waitForPageLoaded();
    }
}
