package com.lab.tests;

import com.lab.pages.HomePage;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SerenityJUnit5Extension.class)
public class OpenHomePageTest {

    HomePage homePage = new HomePage();

    @Test
    void should_open_home_page() {
        homePage.openHomePage();
        assertTrue(homePage.isHomePageLoaded());
    }
}
