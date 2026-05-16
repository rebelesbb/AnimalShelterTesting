package com.lab.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class AnimalDetailsPage extends PageObject {

    private final By adoptButton = By.xpath("//button[contains(.,'Adopt')]");
    private final By animalTitle = By.tagName("h2");

    public boolean isAnimalDetailsLoaded() {
        return $(animalTitle).isPresent() && $(adoptButton).isPresent();
    }

    public void clickAdopt() {
        $(adoptButton).waitUntilClickable().click();
    }
}