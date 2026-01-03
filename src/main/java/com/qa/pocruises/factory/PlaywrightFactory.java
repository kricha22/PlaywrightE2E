package com.qa.pocruises.factory;

import com.microsoft.playwright.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Properties;

public class PlaywrightFactory {
    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;
    Properties properties;
    private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> tlContext = new ThreadLocal<>();
    private static ThreadLocal<Page> tlPage = new ThreadLocal<>();

    public static Playwright getPlaywright() {
        return tlPlaywright.get();
    }

    public static Browser getBrowser() {
        return tlBrowser.get();
    }

    public static BrowserContext getContext() {
        return tlContext.get();
    }

    public static Page getPage() {
        return tlPage.get();
    }

    public Page launchBrowser(Properties properties) {
        //without thread local
        /*playwright = Playwright.create();
        String browserName = properties.getProperty("browser").toLowerCase(Locale.ROOT).trim();
        boolean headless = Boolean.parseBoolean(properties.getProperty("headless"));
        switch (browserName.toLowerCase(Locale.ROOT)) {
            case "chromium" -> browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
            case "firefox" -> browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless));
            case "safari" -> browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(headless));
            case "chrome" -> browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless).setChannel("chrome"));
            default -> System.out.println("enter correct browser");
        };
        context = browser.newContext();
        page = context.newPage();
        page.navigate(properties.getProperty("url").trim());
        return page;*/

        //with thread local
        tlPlaywright.set(Playwright.create());
        String browserName = properties.getProperty("browser").toLowerCase(Locale.ROOT).trim();
        boolean headless = Boolean.parseBoolean(properties.getProperty("headless"));
        switch (browserName.toLowerCase(Locale.ROOT)) {
            case "chromium" -> tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless)));
            case "firefox" -> tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless)));
            case "safari" -> tlBrowser.set(getPlaywright().webkit().launch(new BrowserType.LaunchOptions().setHeadless(headless)));
            case "chrome" -> tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless).setChannel("chrome")));
            default -> System.out.println("enter correct browser");
        };
        tlContext.set(getBrowser().newContext());
        tlPage.set(getContext().newPage());
        getPage().navigate(properties.getProperty("url").trim());
        return getPage();
    }

    public Properties initProperties() throws IOException {
        FileInputStream fileInputStream = new FileInputStream("./src/test/resources/config/config.properties");
        properties = new Properties();
        properties.load(fileInputStream);
        return properties;
    }
}
