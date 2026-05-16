package com.lab.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class MyAdoptionsPage extends PageObject {

    private final By title = By.xpath("//*[contains(text(),'Your Adoptions')]");
    private final By adoptionContent = By.xpath(
            "//*[contains(text(),'Adoption ID:') or contains(text(),'Status:') or contains(text(),'No adoptions found.')]"
    );

    public boolean isMyAdoptionsPageLoaded() {
        return $(title).isPresent() && $(title).isVisible();
    }

    public boolean hasAdoptionContent() {
        return $(adoptionContent).isPresent();
    }
}