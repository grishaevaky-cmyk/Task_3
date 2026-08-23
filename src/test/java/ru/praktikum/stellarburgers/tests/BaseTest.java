package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import ru.praktikum.stellarburgers.api.User;
import ru.praktikum.stellarburgers.driver.WebDriverFactory;
import ru.praktikum.stellarburgers.pages.LoginPage;
import ru.praktikum.stellarburgers.pages.MainPage;

/**
 * Базовый класс тестов: запускает и закрывает браузер.
 * Браузер задаётся при запуске: {@code mvn test -Dbrowser=yandex}, по умолчанию — Google Chrome.
 */
public abstract class BaseTest {

    private static final String BROWSER_PROPERTY = "browser";

    protected WebDriver driver;

    @Before
    public void startBrowser() {
        String browserName = System.getProperty(BROWSER_PROPERTY, WebDriverFactory.CHROME);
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
