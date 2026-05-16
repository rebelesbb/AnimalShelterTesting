package com.lab.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class AdoptAnimalPage extends PageObject {

    private final By pickupDateField = By.xpath("//input[@type='date']");
    private final By detailsField = By.xpath("//textarea");
    private final By submitButton = By.xpath("//button[contains(.,'Send Request')]");
    private final By successTitle = By.xpath("//*[contains(text(),'Adoption Request Submitted')]");
    private final By successOkButton = By.xpath("//button[contains(.,'OK')]");

    public boolean isAdoptPageLoaded() {
        return $(pickupDateField).isPresent()
                && $(detailsField).isPresent()
                && $(submitButton).isPresent();
    }

    public void enterPickupDate(String pickupDate) {
        $(pickupDateField).waitUntilVisible().clear();
        $(pickupDateField).type(pickupDate);
    }

    public void enterDetails(String details) {
        $(detailsField).waitUntilVisible().clear();
        $(detailsField).type(details);
    }

    public void clickSendRequest() {
        $(submitButton).waitUntilClickable().click();
    }

    public void submitAdoption(String pickupDate, String details) {
        enterPickupDate(pickupDate);
        enterDetails(details);
        clickSendRequest();
    }

    public boolean isSuccessVisible() {
        return $(successTitle).isPresent() && $(successTitle).isVisible();
    }

    public void clickSuccessOk() {
        $(successOkButton).waitUntilClickable().click();
    }
}