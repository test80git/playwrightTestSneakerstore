package ru.kuz.playwrighttestsneakerstore.com.components;

import com.microsoft.playwright.Page;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class BaseComponent {
    protected final Page page;

//    protected BaseComponent(final Page page){
//        this.page = page;
//    }
}
