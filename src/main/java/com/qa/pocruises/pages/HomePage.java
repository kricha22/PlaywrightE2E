package com.qa.pocruises.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private Page page;
    private String diningChoiceEditCta = "data-testid=edit-preference";
    private String firstSeatingInput = "data-testid=dining-option-F";
    private String firstSeatingOptions = "//select[@class='p-sm border border-stroke-default w-full max-w-[300px]']";
    private String saveDiningCta = "data-testid=save-button";
    private String selectedDiningPref = "//input[@name='diningPreference' and @checked]/following-sibling::label/span[2]";
    private String myCruise = "//div[@aria-label='Select My Cruises']";
    private String enhanceMyHoliday = "//span[contains(text(),'Enhance my holiday')]";
    private String dining = "//a[contains(text(),'Dining')]";

    public HomePage(Page page) {
        this.page = page;
    }

    public void updateDiningChoice() {
        page.click(diningChoiceEditCta);
        page.check(firstSeatingInput);
        page.selectOption(firstSeatingOptions, "2");
        page.click(saveDiningCta);
        page.waitForSelector(diningChoiceEditCta);
    }

    public String getDiningChoice() {
        page.click(diningChoiceEditCta);
        return page.textContent(selectedDiningPref);
    }

    public DiningPage navigateToDiningPage() {
        page.click(myCruise);
        page.click(enhanceMyHoliday);
        page.click(dining);
        page.waitForLoadState();
        return new DiningPage();
    }
}
