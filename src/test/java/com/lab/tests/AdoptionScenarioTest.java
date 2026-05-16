package com.lab.tests;

import com.lab.model.LoginData;
import com.lab.pages.AdoptAnimalPage;
import com.lab.pages.AnimalDetailsPage;
import com.lab.pages.HomePage;
import com.lab.pages.LoginPage;
import com.lab.pages.MyAdoptionsPage;
import com.lab.pages.UserProfilePage;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SerenityJUnit5Extension.class)
public class AdoptionScenarioTest {

    HomePage homePage = new HomePage();
    LoginPage loginPage = new LoginPage();
    AnimalDetailsPage animalDetailsPage = new AnimalDetailsPage();
    AdoptAnimalPage adoptAnimalPage = new AdoptAnimalPage();
    UserProfilePage userProfilePage = new UserProfilePage();
    MyAdoptionsPage myAdoptionsPage = new MyAdoptionsPage();

    private static final LoginData USER =
            new LoginData("username_1", "parola");

    @Test
    void should_login_adopt_first_animal_view_adoptions_and_logout() {
        homePage.openHomePage();
        assertTrue(homePage.isHomePageLoaded());
        assertTrue(homePage.isProfileVisible());

        homePage.clickProfile();
        assertTrue(loginPage.isLoginPageLoaded());

        loginPage.loginWith(USER.getUsername(), USER.getPassword());
        assertTrue(userProfilePage.isUserProfileLoaded());

        homePage.clickHome();
        assertTrue(homePage.isHomePageLoaded());

        assertTrue(homePage.isFirstAnimalVisible());
        homePage.clickFirstAnimal();

        assertTrue(animalDetailsPage.isAnimalDetailsLoaded());
        animalDetailsPage.clickAdopt();

        assertTrue(adoptAnimalPage.isAdoptPageLoaded());
        adoptAnimalPage.submitAdoption("06-01-2026", "Automated adoption request for VVSS lab.");

        assertTrue(adoptAnimalPage.isSuccessVisible());
        adoptAnimalPage.clickSuccessOk();

        assertTrue(homePage.isHomePageLoaded());

        homePage.clickProfile();
        assertTrue(userProfilePage.isUserProfileLoaded());

        userProfilePage.clickViewMyAdoptions();
        assertTrue(myAdoptionsPage.isMyAdoptionsPageLoaded());
        assertTrue(myAdoptionsPage.hasAdoptionContent());

        homePage.clickProfile();
        assertTrue(userProfilePage.isUserProfileLoaded());
        userProfilePage.logout();
    }
}