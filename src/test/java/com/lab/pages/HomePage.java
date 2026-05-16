package com.lab.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class HomePage extends PageObject {

    private final By body = By.tagName("body");
    private final By firstAnimalCard = By.cssSelector(".animal-card");
    private final By profileButton = By.xpath("//img[@alt='Profile']");
    private final By homeButton = By.xpath("//img[@alt='Home']");

    public void openHomePage() {
        openUrl("http://localhost:3000/");
    }

    public void openLoginPage() {
        openUrl("http://localhost:3000/login");
    }

    public boolean isHomePageLoaded() {
        return $(body).isVisible();
    }

    public void clickFirstAnimal() {
        $(firstAnimalCard).waitUntilClickable().click();
    }

    public boolean isFirstAnimalVisible() {
        return $(firstAnimalCard).isPresent() && $(firstAnimalCard).isVisible();
    }

    public void clickProfile() {
        $(profileButton).waitUntilClickable().click();
    }

    public boolean isProfileVisible() {
        return $(profileButton).isPresent() && $(profileButton).isVisible();
    }

    public void clickHome() {
        $(homeButton).waitUntilClickable().click();
    }
}