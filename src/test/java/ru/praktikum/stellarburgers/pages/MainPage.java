package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Главная страница с конструктором бургера: вкладки разделов ингредиентов,
 * кнопка входа для неавторизованного пользователя и кнопка оформления заказа для авторизованного.
 */
public class MainPage extends BasePage {

    public static final String URL = BASE_URL + "/";

    private static final String ACTIVE_TAB_CLASS = "tab_tab_type_current";
    private static final int SCROLL_TOLERANCE_IN_PIXELS = 5;

    private final By pageTitle = By.xpath("//h1[text()='Соберите бургер']");
    private final By bunsTab = By.xpath("//div[contains(@class,'tab_tab__')][span[text()='Булки']]");
    private final By saucesTab = By.xpath("//div[contains(@class,'tab_tab__')][span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[contains(@class,'tab_tab__')][span[text()='Начинки']]");
    private final By bunsSectionTitle = By.xpath("//h2[text()='Булки']");
    private final By saucesSectionTitle = By.xpath("//h2[text()='Соусы']");
    private final By fillingsSectionTitle = By.xpath("//h2[text()='Начинки']");
    private final By ingredientsList = By.xpath("//div[contains(@class,'BurgerIngredients_ingredients__menuContainer')]");
    private final By orderBasket = By.xpath("//div[contains(@class,'BurgerConstructor_basket__container')]");
    private final By loginToAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By placeOrderButton = By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу Stellar Burgers")
    public MainPage open() {
        openPage(URL);
        return waitForPageLoaded();
    }

    @Step("Дождаться загрузки конструктора бургера")
    public MainPage waitForPageLoaded() {
        waitForVisibility(pageTitle);
        waitForVisibility(ingredientsList);
        waitForVisibility(orderBasket);
        waitForIngredientImagesLoaded();
        return this;
    }

    @Step("Проверить, что открыта главная страница с конструктором")
    public boolean isOpened() {
        return isElementDisplayed(pageTitle) && isElementDisplayed(ingredientsList);
    }

    @Step("Кликнуть по кнопке «Войти в аккаунт»")
    public void clickLoginToAccountButton() {
        click(loginToAccountButton);
    }

    @Step("Проверить, что отображается кнопка «Оформить заказ»")
    public boolean isPlaceOrderButtonDisplayed() {
        return isElementDisplayed(placeOrderButton);
    }

    @Step("Кликнуть по вкладке «Булки»")
    public void clickBunsTab() {
        click(bunsTab);
    }

    @Step("Кликнуть по вкладке «Соусы»")
    public void clickSaucesTab() {
        click(saucesTab);
    }

    @Step("Кликнуть по вкладке «Начинки»")
    public void clickFillingsTab() {
        click(fillingsTab);
    }

    @Step("Проверить, что вкладка «Булки» активна")
    public boolean isBunsTabActive() {
        return isTabActive(bunsTab);
    }

    @Step("Проверить, что вкладка «Соусы» активна")
    public boolean isSaucesTabActive() {
        return isTabActive(saucesTab);
    }

    @Step("Проверить, что вкладка «Начинки» активна")
    public boolean isFillingsTabActive() {
        return isTabActive(fillingsTab);
    }

    @Step("Проверить, что открыт раздел «Булки»")
    public boolean isBunsSectionOpened() {
        return isSectionOpened(bunsSectionTitle);
    }

    @Step("Проверить, что открыт раздел «Соусы»")
    public boolean isSaucesSectionOpened() {
        return isSectionOpened(saucesSectionTitle);
    }

    @Step("Проверить, что открыт раздел «Начинки»")
    public boolean isFillingsSectionOpened() {
        return isSectionOpened(fillingsSectionTitle);
    }

    /**
     * Пока картинки ингредиентов не загрузились, список короче обычного и прокручивается не до конца.
     */
    private void waitForIngredientImagesLoaded() {
        wait.until(driver -> (Boolean) ((JavascriptExecutor) driver).executeScript(
                "var images = arguments[0].querySelectorAll('img');"
                        + "if (images.length === 0) { return false; }"
                        + "for (var i = 0; i < images.length; i++) {"
                        + "    if (!images[i].complete || images[i].naturalHeight === 0) { return false; }"
                        + "}"
                        + "return true;",
                waitForVisibility(ingredientsList)));
    }

    private boolean isTabActive(By tabLocator) {
        try {
            return wait.until(ExpectedConditions.attributeContains(tabLocator, "class", ACTIVE_TAB_CLASS));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Список ингредиентов прокручивается внутри своего контейнера, поэтому признак открытого раздела —
     * заголовок раздела у верхней границы списка. Последний раздел списка нельзя прокрутить к самому верху,
     * для него достаточно, чтобы список был прокручен до конца, а заголовок был виден.
     */
    private boolean isSectionOpened(By sectionTitleLocator) {
        try {
            return wait.until(driver -> isSectionTitleAtListTop(sectionTitleLocator));
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean isSectionTitleAtListTop(By sectionTitleLocator) {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "var title = arguments[0].getBoundingClientRect();"
                        + "var list = arguments[1];"
                        + "var listArea = list.getBoundingClientRect();"
                        + "var tolerance = arguments[2];"
                        + "var titleAtTop = Math.abs(title.top - listArea.top) <= tolerance;"
                        + "var listScrolledToEnd = list.scrollTop + list.clientHeight >= list.scrollHeight - tolerance;"
                        + "var titleVisible = title.top >= listArea.top - tolerance && title.top < listArea.bottom;"
                        + "return titleAtTop || (listScrolledToEnd && titleVisible);",
                waitForVisibility(sectionTitleLocator),
                waitForVisibility(ingredientsList),
                SCROLL_TOLERANCE_IN_PIXELS);
    }
}
