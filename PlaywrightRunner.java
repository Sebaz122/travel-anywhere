package com.sabre.profilesui.qa;

import com.microsoft.playwright.*;
import org.testng.annotations.BeforeClass;

public abstract class PlaywrightRunner {
    static String atkToken = System.getProperty("atkToken");
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    @BeforeClass(alwaysRun=true)
    public void initializePlaywright()
    {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false));
        BrowserContext context = browser.newContext();
        page = context.newPage();
    }
}
