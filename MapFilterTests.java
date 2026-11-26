package com.sabre.profilesui.qa;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MapFilterTests extends PlaywrightRunner {
//    static String atkToken = System.getProperty("atkToken");
//    private Playwright playwright;
//    private Browser browser;
//    private Page page;

    @BeforeClass
    public void setUp()
    {
//        playwright = Playwright.create();
//        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
//                .setHeadless(false));
//        BrowserContext context = browser.newContext();
//        page = context.newPage();
        page.navigate("http://localhost:3000/");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Login")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("ATK Token")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("ATK Token")).fill(atkToken);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
        page.locator("div").filter(new Locator.FilterOptions().setHasText("+− Leaflet | © OpenStreetMap")).nth(3).click();
        page.locator(".location").first().waitFor();
    }
//    @BeforeMethod
//    public void openReservation()
//    {
//        page.navigate("http://localhost:3000/");
//        page.locator("div").filter(new Locator.FilterOptions().setHasText("+− Leaflet | © OpenStreetMap")).nth(3).click();
//        page.locator(".location").first().waitFor();
//
//    }

    @Test
    public void shouldShowOnlyAirInList() {
        page.locator("input[name=\"hotel\"]").uncheck();
        page.locator("input[name=\"rail\"]").uncheck();
        page.locator("input[name=\"air\"]").check();
        page.locator("input[name=\"car\"]").uncheck();
        page.locator(".location").all().forEach(locator ->
        {
            assertThat(locator.locator(".category")).hasText("Category: AIR");
            assertThat(locator.locator(".btn")).isHidden();
        });
    }
    @Test
    public void shouldShowOnlyCarInList() {
        page.locator("input[name=\"hotel\"]").uncheck();
        page.locator("input[name=\"rail\"]").uncheck();
        page.locator("input[name=\"air\"]").uncheck();
        page.locator("input[name=\"car\"]").check();
        page.locator(".location").all().forEach(locator ->
        {
            assertThat(locator.locator(".category")).hasText("Category: CAR");
            assertThat(locator.locator(".btn")).isHidden();
        });
    }
    @Test
    public void shouldShowOnlyHotelInList() {
        page.locator("input[name=\"hotel\"]").check();
        page.locator("input[name=\"rail\"]").uncheck();
        page.locator("input[name=\"air\"]").uncheck();
        page.locator("input[name=\"car\"]").uncheck();
        page.locator(".location").all().forEach(locator ->
        {
            assertThat(locator.locator(".category")).hasText("Category: HOTEL");
            assertThat(locator.locator(".btn")).isVisible();
        });
    }
    @Test
    public void shouldShowOnlyRailInList() {
        page.locator("input[name=\"hotel\"]").uncheck();
        page.locator("input[name=\"rail\"]").check();
        page.locator("input[name=\"air\"]").uncheck();
        page.locator("input[name=\"car\"]").uncheck();
        page.locator(".location").all().forEach(locator ->
        {
            assertThat(locator.locator(".category")).hasText("Category: RAIL");
            assertThat(locator.locator(".btn")).isHidden();
        });
    }
}
