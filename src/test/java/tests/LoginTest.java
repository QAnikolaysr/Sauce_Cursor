package tests;

import base.BaseTest;
import enums.LoginErrorMessage;
import enums.User;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    private void openLoginPage() {
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @Test
    void successfulLoginStandardUser() {
        openLoginPage();
        loginPage.login(User.STANDARD.username(), User.STANDARD.password());
        assertTrue(loginPage.getCurrentUrl().contains("/inventory.html"),
                "URL should contain /inventory.html after successful login");
        assertEquals("Swag Labs", loginPage.getPageTitle(),
                "Page title should be 'Swag Labs' after successful login");
    }

    @Test
    void lockedOutUserShouldSeeErrorMessage() {
        openLoginPage();
        loginPage.login(User.LOCKED_OUT.username(), User.LOCKED_OUT.password());
        String expectedMessage = LoginErrorMessage.LOCKED_OUT_USER.text();
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for locked_out_user");
        assertEquals(expectedMessage, loginPage.getErrorMessageText(),
                "Error message text should describe locked_out_user being locked");
    }

    @Test
    void successfulLoginProblemUser() {
        openLoginPage();
        loginPage.login(User.PROBLEM.username(), User.PROBLEM.password());
        assertTrue(loginPage.getCurrentUrl().contains("/inventory.html"),
                "URL should contain /inventory.html after successful login");
    }

    @Test
    void successfulLoginPerformanceGlitchUser() {
        openLoginPage();
        loginPage.login(User.PERFORMANCE_GLITCH.username(), User.PERFORMANCE_GLITCH.password());
        assertTrue(loginPage.getCurrentUrl().contains("/inventory.html"),
                "URL should contain /inventory.html after successful login");
    }

    @Test
    void successfulLoginErrorUser() {
        openLoginPage();
        loginPage.login(User.ERROR.username(), User.ERROR.password());
        assertTrue(loginPage.getCurrentUrl().contains("/inventory.html"),
                "URL should contain /inventory.html after successful login");
    }

    @Test
    void successfulLoginVisualUser() {
        openLoginPage();
        loginPage.login(User.VISUAL.username(), User.VISUAL.password());
        assertTrue(loginPage.getCurrentUrl().contains("/inventory.html"),
                "URL should contain /inventory.html after successful login");
    }

    @Test
    void invalidCredentialsShouldShowErrorMessage() {
        openLoginPage();
        loginPage.login(User.INVALID.username(), User.INVALID.password());
        String expectedMessage = LoginErrorMessage.INVALID_CREDENTIALS.text();
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid credentials");
        assertEquals(expectedMessage, loginPage.getErrorMessageText(),
                "Error message text should describe invalid username/password");
    }
}

