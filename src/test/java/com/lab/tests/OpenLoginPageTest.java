package com.lab.tests;

import com.lab.pages.HomePage;
import com.lab.pages.LoginPage;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SerenityJUnit5Extension.class)
public class OpenLoginPageTest {

    HomePage homePage = new HomePage();
    LoginPage loginPage = new LoginPage();

    @Test
    void should_open_login_page() {
        homePage.openHomePage();
        assertTrue(homePage.isHomePageLoaded());
        assertTrue(homePage.isProfileVisible());

        homePage.clickProfile();

        assertTrue(loginPage.isLoginPageLoaded());
    }
}