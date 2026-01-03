package com.qa.pocruises.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;
    private String bookingRef = "id=bookingReference";
    private String firstName = "id=firstName";
    private String lastName = "id=lastName";
    private String date = "id=dob-day";
    private String month = "id=dob-month";
    private String year = "id=dob-year";
    private String manageMyBookingCta = "//*[@data-linktext='Manage my booking']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public HomePage loginAndNavigateToHomePage() {
        page.click("id=onetrust-accept-btn-handler");
        page.fill(bookingRef, "2J4G9J");
        page.fill(firstName, "Test");
        page.fill(lastName, "wait");
        page.fill(date, "01");
        page.fill(month, "01");
        page.fill(year, "1999");
        page.click(manageMyBookingCta);
        page.waitForLoadState();
        return new HomePage(page);
    }

}
