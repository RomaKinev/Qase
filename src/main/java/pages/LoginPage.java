package pages;

import com.codeborne.selenide.Selenide;
import lombok.extern.log4j.Log4j2;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.$;
import static dict.Elements.*;

@Log4j2
public class LoginPage {

    private final String LOGIN = "[name='email']";
    private final String PASSWORD = "[name='password']";

    public LoginPage isPageOpened() {
        $(byText(LOG_IN)).shouldBe(visible);
        return this;
    }

    public LoginPage open() {
        log.info("Open login page");
        Selenide.open("/login");
        return this;
    }

    public ProjectsPage login(String user, String password) {
        log.info("Login to Qase");
        $(shadowCss("#accept", "#usercentrics-cmp-ui")).click();
        $(LOGIN).setValue(user);
        $(PASSWORD).setValue(password);
        $(byText(SIGN_IN)).click();
        $(byText(PROJECTS)).shouldBe(visible);
        return new ProjectsPage();
    }
}
