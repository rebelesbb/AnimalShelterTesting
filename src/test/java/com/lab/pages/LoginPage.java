package com.lab.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {

    private final By usernameField = By.xpath("//input[@type='text' and contains(@placeholder,'username')]");
    private final By passwordField = By.xpath("//input[@type='password' and contains(@placeholder,'password')]");
    private final By loginButton = By.xpath("//button[@type='submit' and contains(.,'Log in')]");
    private final By errorMessage = By.xpath("//*[contains(text(),'Incorrect username or password')]");
    private final By signupLink = By.xpath("//a[contains(@href,'/signup')]");

    public boolean isLoginPageLoaded() {
        return $(usernameField).isPresent() && $(passwordField).isPresent() && $(loginButton).isPresent();
    }

    public void enterUsername(String username) {
        $(usernameField).waitUntilVisible().clear();
        $(usernameField).type(username);
    }

    public void enterPassword(String password) {
        $(passwordField).waitUntilVisible().clear();
        $(passwordField).type(password);
    }

    public void clickLogin() {
        $(loginButton).waitUntilClickable().click();
    }

    public void loginWith(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isErrorVisible() {
        return $(errorMessage).isPresent() && $(errorMessage).isVisible();
    }

    public boolean isStillOnLoginPage() {
        return $(signupLink).isPresent() || $(usernameField).isPresent();
    }
}