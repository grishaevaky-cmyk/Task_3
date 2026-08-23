package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Общая часть всех страниц: адрес приложения, ожидания и элементы шапки сайта,
 * которая отображается на каждой странице Stellar Burgers.
 */
public abstract class BasePage {

    protected static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    private static final Duration ELEMENT_TIMEOUT = Duration.ofSeconds(15);

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By constructorHeaderLink = By.xpath("//p[text()='Конструктор']");
    private final By stellarBurgersLogo = By.xpath("//div[contains(@class,'AppHeader_header__logo')]");
    private final By personalAccountHeaderLink = By.xpath("//p[text()='Личный Кабинет']");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ELEMENT_TIMEOUT);
    }

    @Step("Кликнуть по кнопке «Конструктор» в шапке сайта")
    public void clickConstructorHeaderLink() {
        click(constructorHeaderLink);
    }

    @Step("Кликнуть по логотипу Stellar Burgers")
    public void clickStellarBurgersLogo() {
        click(stellarBurgersLogo);
    }

    @Step("Кликнуть по кнопке «Личный кабинет» в шапке сайта")
    public void clickPersonalAccountHeaderLink() {
        click(personalAccountHeaderLink);
    }

    protected void openPage(String url) {
        driver.get(url);
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void typeInto(By locator, String text) {
        waitForVisibility(locator).sendKeys(text);
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
