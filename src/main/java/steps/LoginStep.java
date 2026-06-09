package steps;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import pages.LoginPage;

@Log4j2
public class LoginStep {

    LoginPage loginPage;

    public LoginStep() {
        loginPage = new LoginPage();
    }

    @Step("Login as {email}")
    public void auth(String email, String password) {
        log.info("Login with email: " + email);
        loginPage.open()
                .isPageOpened()
                .login(email, password);
    }
}
