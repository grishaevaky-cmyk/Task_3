package ru.praktikum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import ru.praktikum.stellarburgers.pages.MainPage;

import static org.junit.Assert.assertTrue;

@DisplayName("Разделы конструктора")
public class ConstructorTabsTest extends BaseTest {

    private MainPage mainPage;

    @Before
    public void openMainPage() {
        mainPage = new MainPage(driver).open();
    }

    @Test
    @DisplayName("Клик по вкладке «Булки» открывает раздел булок")
    @Description("Вкладка «Булки» становится активной, а список ингредиентов прокручивается к разделу булок")
    public void clickOnBunsTabOpensBunsSection() {
        mainPage.clickSaucesTab();

        mainPage.clickBunsTab();

        assertTrue("Вкладка «Булки» должна стать активной", mainPage.isBunsTabActive());
        assertTrue("Должен открыться раздел «Булки»", mainPage.isBunsSectionOpened());
    }

    @Test
    @DisplayName("Клик по вкладке «Соусы» открывает раздел соусов")
    @Description("Вкладка «Соусы» становится активной, а список ингредиентов прокручивается к разделу соусов")
    public void clickOnSaucesTabOpensSaucesSection() {
        mainPage.clickSaucesTab();

        assertTrue("Вкладка «Соусы» должна стать активной", mainPage.isSaucesTabActive());
        assertTrue("Должен открыться раздел «Соусы»", mainPage.isSaucesSectionOpened());
    }

    @Test
    @DisplayName("Клик по вкладке «Начинки» открывает раздел начинок")
    @Description("Вкладка «Начинки» становится активной, а список ингредиентов прокручивается к разделу начинок")
    public void clickOnFillingsTabOpensFillingsSection() {
        mainPage.clickFillingsTab();

        assertTrue("Вкладка «Начинки» должна стать активной", mainPage.isFillingsTabActive());
        assertTrue("Должен открыться раздел «Начинки»", mainPage.isFillingsSectionOpened());
    }
}
