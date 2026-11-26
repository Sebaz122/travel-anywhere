package com.sabre.profilesui.qa;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MainPage {
    private final Page page;

    public MainPage(Page page)
    {
        this.page=page;
    }
    public MainPage open()
    {
        page.navigate("https://localhost:3000/");
        return this;
    }

    public MainPage clickOnMap() {
        page.locator("div").filter(new Locator.FilterOptions().setHasText("+− Leaflet | © OpenStreetMap")).nth(3).click();
        return this;
    }
}
