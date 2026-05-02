package ru.kuz.playwrighttestsneakerstore.com.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import ru.kuz.playwrighttestsneakerstore.com.utils.BasePageFactory;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.kuz.playwrighttestsneakerstore.com.config.ConfigurationManager.config;

public class LoginPage extends BasePage {

    // Локаторы
    private static final String USERNAME_INPUT = "#username";
    private static final String PASSWORD_INPUT = "#password";
    private static final String LOGIN_BUTTON = "button:has-text('Войти')";

    @Step("Открытие страницы с авторизацией")
    public LoginPage open(){
        page.navigate(config().baseUrl());
        return this;
    }

    @Step("Получение title на странице Вход в  магазин кросссовок")
    public String title() {
        return page.title();
    }

    @Step("Проверка значения поля логина {expectedValue}")
    public LoginPage verifyTitleValue(String expectedValue){
        assertEquals(this.title(), expectedValue);
        return this;
    }

    @Step("Ввод логина {username} и пароля {password}")
    public LoginPage login(String username, String password){
        page.fill("id=username", username);
        page.fill("id=password", password);
        return this;
    }

    @Step("Выбор скидки {discount}")
    public LoginPage discount(String discount){
        page.check("id="+discount);
        return this;
    }

    @Step("Выбор пользователя {userName}")
    public LoginPage selectUser(String userName){
        // Ищем .user-card, который содержит текст с нужным username
        page.locator(".user-card", new Page.LocatorOptions().setHasText(userName)).click();
        return this;
    }

    @Step("Нажатие на кнопку Войти}")
    public CatalogPage clickButtonInput(){
        page.waitForNavigation(() -> {
            page.click(LOGIN_BUTTON);
        });
//        page.click("text=Войти"); // Самый простой
        return BasePageFactory.createInstance(page, CatalogPage.class);
    }

    @Step("Проверка значения поля логина {expectedValue}")
    public LoginPage verifyUsernameValue(String expectedValue){
        assertThat(page.locator(USERNAME_INPUT)).hasValue(expectedValue);
        return this;
    }

    @Step("Проверка значения поля пароля <expectedValue>")
    public LoginPage verifyPasswordValue(String expectedValue){
        assertThat(page.locator(PASSWORD_INPUT)).hasValue(expectedValue);
        return this;
    }

    @Step("Проверка, что поле логина пустое")
    public LoginPage verifyUsernameEmpty(){
        String actualValue = page.inputValue(USERNAME_INPUT);
        assertEquals("", actualValue, "Поле логина должно быть пустым");
        return this;
    }

    @Step("Проверка, что поле пароля пустое")
    public LoginPage verifyPasswordEmpty(){
        String actualValue = page.inputValue(PASSWORD_INPUT);
        assertEquals("", actualValue, "Поле пароля должно быть пустым");
        return this;
    }
}
