package com.lab.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class UserProfilePage extends PageObject {

    private final By viewAdoptionsButton = By.xpath("//button[contains(.,'View Your Adoptions')]");
    private final By logoutButton = By.xpath("//*[contains(text(),'Logout') or contains(text(),'Log out')]");

    public boolean isUserProfileLoaded() {
        return $(viewAdoptionsButton).isPresent() && $(viewAdoptionsButton).isVisible();
    }

    public void clickViewMyAdoptions() {
        $(viewAdoptionsButton).waitUntilClickable().click();
    }

    public void logout() {
        $(logoutButton).waitUntilClickable().click();
    }
}