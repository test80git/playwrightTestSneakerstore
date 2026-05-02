package ru.kuz.playwrighttestsneakerstore.com.tests;

import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() {
        loginPage.open();
        assertThat(page).hasURL("https://sneakerstore.test-api-web.ru/login.html");
        assertThat(page).hasTitle("Вход в магазин кроссовок");


                loginPage.login("FedyaMel", "password")
                .verifyUsernameValue("FedyaMel")
                .discount("discountQuantity")
                .discount("discountSum")
                .discount("discountPromo")

                .selectUser("Pushkin")
                .verifyUsernameValue("Pushkin")
                .verifyPasswordValue("password")
                .selectUser("Toma1990")
                        .verifyUsernameValue("Toma1990")
                .verifyPasswordValue("password");

        loginPage.clickButtonInput();
        System.out.println("Login successful");
    }
}
