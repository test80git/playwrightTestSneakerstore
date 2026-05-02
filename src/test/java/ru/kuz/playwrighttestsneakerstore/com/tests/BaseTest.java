package ru.kuz.playwrighttestsneakerstore.com.tests;

import com.google.common.collect.ImmutableMap;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.qameta.allure.Attachment;
import lombok.SneakyThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;
import ru.kuz.playwrighttestsneakerstore.com.pages.BasePage;
import ru.kuz.playwrighttestsneakerstore.com.pages.CartPage;
import ru.kuz.playwrighttestsneakerstore.com.pages.CatalogPage;
import ru.kuz.playwrighttestsneakerstore.com.pages.LoginPage;
import ru.kuz.playwrighttestsneakerstore.com.utils.BasePageFactory;
import ru.kuz.playwrighttestsneakerstore.com.utils.BrowserManager;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;

import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;
import static ru.kuz.playwrighttestsneakerstore.com.config.ConfigurationManager.config;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext browserContext;
    protected Page page;
    protected LoginPage loginPage;
    protected CatalogPage catalogPage;
    protected CartPage cartPage;
    private boolean needVideo;

    @RegisterExtension
    AfterTestExecutionCallback callback = context -> {
        Optional<Throwable> exception = context.getExecutionException();
        if (exception.isPresent()) {
            needVideo = true;
            captureScreenshotOnFailure();
        }
    };

    @AfterEach
    public void attach() {
        browserContext.close();
        if (config().video() && needVideo) {
            captureVideo();
        }
        needVideo = false;
    }

    @BeforeEach
    public void createContext() {
        if (config().video()) {
            browserContext = browser.newContext(new Browser.NewContextOptions()
                    .setRecordVideoDir(Paths.get(config().testVideoPath())));
        } else {
            browserContext = browser.newContext();
        }
        page = browserContext.newPage();
        loginPage = createInstance(page, LoginPage.class);
        catalogPage = createInstance(page, CatalogPage.class);
        cartPage = createInstance(page, CartPage.class);
    }

    @Attachment(value = "Test Video", type = "video/webm")
    @SneakyThrows
    private byte[] captureVideo() {
        return Files.readAllBytes(page.video().path());
    }

    @Attachment(value = "Failed Test Case Screenshot", type = "image/png")
    @SneakyThrows
    private byte[] captureScreenshotOnFailure() {
        return page.screenshot();
    }

    protected <T extends BasePage> T createInstance(Page page, Class<T> basePage) {
        return BasePageFactory.createInstance(page, basePage);
    }

    @BeforeAll
    public void initBrowser() {
        playwright = Playwright.create();
        browser = BrowserManager.getBrowser(playwright);

        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("Plarform", System.getProperty("os.name"))
                        .put("Version", System.getProperty("os.version"))
                        .put("Browser", config().browser().toUpperCase())
                        .put("Context URL", config().baseUrl())
                        .build(),
                config().allureResultDir() + "/");
    }

    @AfterAll
    public void close() {
        browser.close();
        playwright.close();
    }

}
