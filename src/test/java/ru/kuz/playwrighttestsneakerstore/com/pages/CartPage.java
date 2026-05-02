package ru.kuz.playwrighttestsneakerstore.com.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import ru.kuz.playwrighttestsneakerstore.com.components.Header;

import static org.assertj.core.api.Assertions.assertThat;
import static ru.kuz.playwrighttestsneakerstore.com.config.ConfigurationManager.config;

public class CartPage extends BasePage{

    private Header header;

    @Override
    public void initComponents() {
        header = new Header(page);
    }

    public CartPage() {
        // для фабрики
    }

    public CartPage(Page page) {
        this.page = page;
        page.setDefaultTimeout(config().timeout());
    }

    // по классу summary-row, затем второй span
    private static final String ITEMS_COUNT_LOCATOR = "//span[text()='Товаров в корзине:']/following-sibling::span";
    private static final String ITEMS_SUM_LOCATOR = "//span[text()='Сумма без скидки:']/following-sibling::span";
    private static final String DISCOUNT_LOCATOR = "//span[text()='Скидка:']/following-sibling::span";
    private static final String ITEMS_TOTAL_LOCATOR = "//span[text()='ИТОГО:']/following-sibling::span";

    @Step("Получение количества товаров в корзине")
    public int getItemsCount() {
        String text = page.locator(ITEMS_COUNT_LOCATOR)
                .textContent();
        // text = "2 шт" → нужно извлечь число 2
        String digits = text.replaceAll("\\D+", ""); // оставляем только цифры
        return Integer.parseInt(digits);
    }

    @Step("Получение суммы без скидок товаров в корзине")
    public int getItemsSum() {
        String text = page.locator(ITEMS_SUM_LOCATOR)
                .textContent();
        String digits = text.replaceAll("\\D+", ""); // оставляем только цифры
        return Integer.parseInt(digits);
    }

    @Step("Получение скидки в корзине")
    public int getDiscount() {
        String text = page.locator(DISCOUNT_LOCATOR)
                .textContent();
        String digits = text.replaceAll("\\D+", ""); // оставляем только цифры
        return Integer.parseInt(digits);
    }

    @Step("Получение суммы со скидкой товаров в корзине")
    public int getItemsTotal() {
        String text = page.locator(ITEMS_TOTAL_LOCATOR)
                .textContent();
        String digits = text.replaceAll("\\D+", ""); // оставляем только цифры
        return Integer.parseInt(digits);
    }


    @Step("Проверка, что количество товаров в корзине равно {expectedCount}")
    public CartPage verifyItemsCount(int expectedCount) {
        int actualCount = getItemsCount();
        assertThat(actualCount).isEqualTo(expectedCount);
        return this;
    }

    @Step("Проверка, что сумма без скидок товаров в корзине равно {expectedCount}")
    public CartPage verifyItemsSum(int expectedCount) {
        int actualCount = getItemsSum();
        assertThat(actualCount).isEqualTo(expectedCount);
        return this;
    }
    @Step("Проверка, что скидка в корзине равна {expectedCount}")
    public CartPage verifyDiscount(int expectedCount) {
        int actualCount = getDiscount();
        assertThat(actualCount).isEqualTo(expectedCount);
        return this;
    }

    @Step("Проверка, что сумма без скидок товаров в корзине равно {expectedCount}")
    public CartPage verifyItemsTotal(int expectedCount) {
        int actualCount = getItemsTotal();
        assertThat(actualCount).isEqualTo(expectedCount);
        return this;
    }

}
