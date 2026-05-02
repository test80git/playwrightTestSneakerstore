package ru.kuz.playwrighttestsneakerstore.com.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.kuz.playwrighttestsneakerstore.com.pages.CatalogPage;

public class E2ETest extends BaseTest {


    @Test
    void testAddMultipleProductsToCart() {
        CatalogPage catalogPage = loginPage
                .open()
                .selectUser("FedyaMel")
                .verifyUsernameValue("FedyaMel")
                .clickButtonInput();

        // Добавление первого товара
        catalogPage.addProductToCart("Кроссовки Nike Air Max 90", "42 (43)");

        // Добавление второго товара
        catalogPage.addProductToCart("Кроссовки беговые Adidas Ultraboost 22", "43 (44)");

        catalogPage.clickCart();
        cartPage.verifyItemsCount(2)
                .verifyItemsSum(23400)
                .verifyItemsTotal(23400);

    }

    @Test
    void testAddMultipleProductsToCartWithDiscountQuantity() {
        CatalogPage catalogPage = loginPage.open()
                .selectUser("FedyaMel")
                .verifyUsernameValue("FedyaMel")
                .discount("discountQuantity")
                .clickButtonInput();

        // Добавление первого товара
        int countQuantity = catalogPage.clickSelectSizeButton("Кроссовки Nike Air Zoom Alphafly Next% 3")
                .selectSize("38 (39)")
                .increaseQuantity()
                .increaseQuantity()
                .decreaseQuantity()
                .increaseQuantity()
                .getCurrentQuantity();
        Assertions.assertEquals(3, countQuantity);
        catalogPage.addToCart();

        catalogPage.clickCart();
        cartPage.verifyItemsCount(3)
                .verifyItemsSum(17400)
                .verifyDiscount(2610)
                .verifyItemsTotal(14790);

    }
}
