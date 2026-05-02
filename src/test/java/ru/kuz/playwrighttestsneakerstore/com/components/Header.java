package ru.kuz.playwrighttestsneakerstore.com.components;

import com.microsoft.playwright.Page;

public final class Header extends BaseComponent{
    public Header(Page page) {
        super(page);
    }
    public void clickOnCatalog(){
        page.click("#catalogLink");
    }

    public void clickOnCart(){
        page.click("#cartLink");
    }

    public void clickOnSwitchUser(){
        page.click("#switchUserBtn");
    }

    public void clickOnLogout(){
        page.click("#logoutBtn");
    }

}
