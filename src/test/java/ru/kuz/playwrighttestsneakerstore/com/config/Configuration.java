package ru.kuz.playwrighttestsneakerstore.com.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties",
        "classpath:config.properties",
        "classpath:allure.properties"})
public interface Configuration extends Config {

    @Key("allure.results.directory")
    String allureResultDir();

    // ==============================
    // Базовые настройки приложения
    // ==============================

    @Key("base.url")
    @DefaultValue("https://sneakerstore.test-api-web.ru/")
    String baseUrl();

    @Key("base.test.video.path")
    @DefaultValue("build/testvideo")
    String testVideoPath();

    // ==============================
    // Настройки браузера Playwright
    // ==============================

    @Key("browser")
    @DefaultValue("chromium")
    String browser();

    @Key("headless")
    @DefaultValue("false")
    Boolean headless();

    @Key("slow.motion")
    @DefaultValue("50")
    Integer slowMotion();

    @Key("timeout")
    @DefaultValue("10000")
    Integer timeout();

    // ==============================
    // Настройки записи видео
    // ==============================

    @Key("video")
    @DefaultValue("true")
    Boolean video();

    @Key("video.size.width")
    @DefaultValue("1280")
    Integer videoSizeWidth();

    @Key("video.size.height")
    @DefaultValue("720")
    Integer videoSizeHeight();

    // ==============================
    // Настройки ожиданий (Waits)
    // ==============================

    @Key("wait.default.timeout")
    @DefaultValue("30")
    Integer defaultWaitTimeout();

    @Key("wait.page.load.timeout")
    @DefaultValue("60")
    Integer pageLoadTimeout();

    @Key("wait.script.timeout")
    @DefaultValue("10")
    Integer scriptTimeout();



}
