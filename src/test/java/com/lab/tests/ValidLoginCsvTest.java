package com.lab.tests;

import com.lab.model.LoginData;
import com.lab.pages.HomePage;
import com.lab.pages.LoginPage;
import com.lab.util.CsvLoginReader;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(SerenityJUnit5Extension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ValidLoginCsvTest {

    HomePage homePage = new HomePage();
    LoginPage loginPage = new LoginPage();

    Stream<LoginData> validLoginData() {
        return CsvLoginReader.readLoginData("test_data/login_valid_data.csv").stream();
    }

    @ParameterizedTest
    @MethodSource("validLoginData")
    void should_login_with_valid_data(LoginData data) {
        homePage.openLoginPage();
        assertTrue(loginPage.isLoginPageLoaded());

        loginPage.loginWith(data.getUsername(), data.getPassword());

        assertTrue(homePage.isHomePageLoaded());
    }
}