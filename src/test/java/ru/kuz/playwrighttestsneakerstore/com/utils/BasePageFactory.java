package ru.kuz.playwrighttestsneakerstore.com.utils;

import com.microsoft.playwright.Page;
import lombok.extern.slf4j.Slf4j;
import ru.kuz.playwrighttestsneakerstore.com.pages.BasePage;

import java.lang.reflect.Parameter;

@Slf4j
public final class BasePageFactory {

    public static <T extends BasePage> T createInstance(final Page page, final Class<T> clazz) {
        try{
            BasePage instance = clazz.getDeclaredConstructor().newInstance();
            instance.setAndConfigurePage(page);
            instance.initComponents();

            return clazz.cast(instance);
        }catch(Exception e){
            log.error("BasePageFactory::createInstance", e);
        }
        throw new NullPointerException("Page class instantiation failed.");
    }

}
