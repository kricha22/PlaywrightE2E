package com.qa.pocruises.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomepageTests extends BaseTest {
    @Test
    public void login() {
        homePage = loginPage.loginAndNavigateToHomePage();
    }

    @Test
    public void validateUpdatePreference() {
        homePage.updateDiningChoice();
        System.out.println("abcgfd");
        Assert.assertEquals(homePage.getDiningChoice(), "FIRST SEATING | Registered preference");
    }
}
