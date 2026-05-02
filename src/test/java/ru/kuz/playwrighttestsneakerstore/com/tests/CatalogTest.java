package ru.kuz.playwrighttestsneakerstore.com.tests;

import org.junit.jupiter.api.Test;
import ru.kuz.playwrighttestsneakerstore.com.pages.CatalogPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CatalogTest extends BaseTest {


    @Test
    void testClickLogout() {
        loginPage
                .open()
                .selectUser("FedyaMel")
                .clickButtonInput();
        // Или через assertEquals
        assertEquals("Каталог кроссовок", catalogPage.title());
        catalogPage
                .clickLogout()
                .verifyPasswordEmpty();
        loginPage.verifyTitleValue("Вход в магазин кроссовок");
    }

    @Test
    void testCatalogTitle() {
        loginPage
                .open()
                .selectUser("FedyaMel")
                .clickButtonInput();

        // Получить текст заголовка
        String titleText = catalogPage.title();
        System.out.println("Title: " + titleText);

        // Проверить заголовок
        assertEquals("Каталог кроссовок", titleText);
    }

    @Test
    void testSelectProductAndSize() {
        loginPage
                .open()
                .selectUser("FedyaMel")
                .verifyUsernameValue("FedyaMel")
                .clickButtonInput()

                .verifyProductIsVisible("Кроссовки Nike Air Max 90")
                .clickSelectSizeButton("Кроссовки Nike Air Max 90")
                .selectSize("42 (43)")
                .addToCart();
    }



//    @Test
//    void testProductPriceCheck() {
//        CatalogPage catalogPage = loginPage
//                .open()
//                .selectUser("FedyaMel")
//                .clickButtonInput();
//
//        catalogPage.verifyProductPrice("Кроссовки Nike Air Max 90", "8 900 ₽")
//                .verifyProductPrice("Кроссовки беговые Adidas Ultraboost 22", "14 500 ₽");
//    }
//
//    @Test
//    void testDisabledSizeButton() {
//        CatalogPage catalogPage = loginPage
//                .open()
//                .selectUser("FedyaMel")
//                .clickButtonInput();
//
//        catalogPage  .verifySizeButtonEnabled("Кроссовки X-Ray 2 Square", false);  // кнопка должна быть неактивной
//    }
}
