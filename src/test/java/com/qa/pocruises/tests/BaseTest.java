package com.qa.pocruises.tests;

import com.microsoft.playwright.Page;
import com.qa.pocruises.factory.PlaywrightFactory;
import com.qa.pocruises.pages.HomePage;
import com.qa.pocruises.pages.LoginPage;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.io.IOException;
import java.util.Properties;

public class BaseTest {
    PlaywrightFactory factory;
    protected Properties properties;
    Page page;
    protected LoginPage loginPage;
    protected HomePage homePage;

    @BeforeTest
    public void setup() throws IOException {
        factory = new PlaywrightFactory();
        properties = factory.initProperties();
        page = factory.launchBrowser(properties);
        loginPage = new LoginPage(page);
        homePage = new HomePage(page);
    }

    @AfterTest
    public void tearDown() {
        page.context().browser().close();
    }
}
