package ru.kuz.playwrighttestsneakerstore.com.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.qameta.allure.Step;
import lombok.extern.slf4j.Slf4j;
import ru.kuz.playwrighttestsneakerstore.com.components.Header;
import ru.kuz.playwrighttestsneakerstore.com.utils.BasePageFactory;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ru.kuz.playwrighttestsneakerstore.com.config.ConfigurationManager.config;

@Slf4j
public class CatalogPage extends BasePage {

    private Header header;

    @Override
    public void initComponents() {
        header = new Header(page);
    }

    public CatalogPage() {
        // для фабрики
    }

    public CatalogPage(Page page) {
        this.page = page;
        page.setDefaultTimeout(config().timeout());
    }

    // Локаторы для каталога
    private static final String PRODUCTS_GRID = "#productsGrid";
    private static final String PRODUCT_CARD = ".product-card";
    private static final String PRODUCT_TITLE = ".product-title";
    private static final String PRODUCT_PRICE = ".product-price";
    private static final String SELECT_SIZE_BUTTON = "button:has-text('Выбрать размер')";

    // Локаторы для модального окна выбора размера (исправленные)
    private static final String SIZE_MODAL = "div[style*='background: white'][style*='border-radius']";
    private static final String SIZE_OPTION = ".size-btn";
    private static final String ADD_TO_CART_BUTTON = "button:has-text('Добавить в корзину')";
    private static final String CLOSE_MODAL_BUTTON = "button:has-text('Отмена')";

    // Локатор для кнопки выбора размера внутри модального окна (например, 42)
    private static final String SIZE_OPTION_BY_TEXT = "button.size-btn:has-text('%s')";
    // Локатор для кнопки выбора количества внутри модального окна (например, "+")
    private static final String QUANTITY_SELECTOR = ".quantity-selector";

    @Step("Получение title на странице каталог")
    public String title() {
        return page.title();
    }

    @Step("Получение всех продуктов")
    public Locator getAllProducts() {
        return page.locator(PRODUCT_CARD);
    }

    @Step("Получение названия продукта {productName}")
    public Locator getProductByName(String productName) {
        return page.locator(PRODUCT_CARD).filter(new Locator.FilterOptions().setHasText(productName));
    }


    @Step("Выбор бренда {brandName}")
    public CatalogPage selectBrand(String brandName) {
        page.locator("#brandFilter").selectOption(brandName);
        return this;
    }

    @Step("Выбор товара по названию '{productName}'")
    public CatalogPage selectProductByName(String productName) {
        Locator product = page.locator(PRODUCT_CARD).filter(new Locator.FilterOptions().setHasText(productName));
        assertThat(product).isVisible();

        // Прокрутка к товару, если нужно
        product.scrollIntoViewIfNeeded();
        return this;
    }

    @Step("Нажатие кнопки 'Выбрать размер' для товара '{productName}'")
    public CatalogPage clickSelectSizeButton(String productName) {
        Locator productCard = page.locator(PRODUCT_CARD).filter(new Locator.FilterOptions().setHasText(productName));
        Locator sizeButton = productCard.locator(SELECT_SIZE_BUTTON);

        assertThat(sizeButton).isVisible();
        sizeButton.click();

        return this;
    }

    @Step("Выбор размера {size} в модальном окне")
    public CatalogPage selectSize(String size) {
        // Ожидаем появления модального окна
        page.waitForSelector(SIZE_MODAL, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(10000));

        // Ищем и нажимаем нужный размер
        String sizeSelector = String.format(SIZE_OPTION_BY_TEXT, size);
        Locator sizeElement = page.locator(sizeSelector);
        assertThat(sizeElement).isVisible();
        sizeElement.click();

        return this;
    }

    @Step("Установление количества {targetQuantity}")
    public CatalogPage setQuantity(int targetQuantity) {
        Locator quantitySelector = page.locator(QUANTITY_SELECTOR);
        quantitySelector.locator(".quantity-input").fill(String.valueOf(targetQuantity));
        return this;
    }

    @Step("Увеличение количества на 1")
    public CatalogPage increaseQuantity() {
           Locator quantitySelector = page.locator(QUANTITY_SELECTOR);
        quantitySelector.locator("button:has-text('+')").click();
        return this;
    }

    @Step("Уменьшение количества на 1")
    public CatalogPage decreaseQuantity() {
        Locator quantitySelector = page.locator(QUANTITY_SELECTOR);
        quantitySelector.locator("button:has-text('-')").click();
        return this;
    }

    @Step("Получение текущего количества")
    public int getCurrentQuantity() {
        Locator quantitySelector = page.locator(QUANTITY_SELECTOR);
        String value = quantitySelector.locator(".quantity-input").inputValue();
        return Integer.parseInt(value);
    }

    @Step("Добавление товара в корзину")
    public CatalogPage addToCart() {
        page.locator(ADD_TO_CART_BUTTON).click();
        return this;
    }


    // ========== Комбинированные методы ==========

    @Step("Выбор товара '{productName}', размера {size} и добавление в корзину")
    public CatalogPage addProductToCart(String productName, String size) {
        clickSelectSizeButton(productName);
        selectSize(size);
        addToCart();
        return this;
    }

    // ========== Проверки ==========

    @Step("Проверка, что товар '{productName}' отображается в каталоге")
    public CatalogPage verifyProductIsVisible(String productName) {
        Locator product = page.locator(PRODUCT_CARD).filter(new Locator.FilterOptions().setHasText(productName));
        assertThat(product).isVisible();
        return this;
    }


    public LoginPage clickLogout() {
        header.clickOnLogout();
        return BasePageFactory.createInstance(page, LoginPage.class);
    }

    public CartPage clickCart(){
        header.clickOnCart();
        return BasePageFactory.createInstance(page, CartPage.class);
    }
}
