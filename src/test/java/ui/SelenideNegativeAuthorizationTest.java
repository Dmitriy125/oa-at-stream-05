package ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;


public class SelenideNegativeAuthorizationTest {

    String validLogin = "admin";
    String validPassword = "secret123";
    String invalidLogin = "admi";
    String invalidPassword = "secret12";


    @BeforeEach
    void authorization() {
        open("http://localhost:8080/login");
    }

    @AfterEach
    void teardown() {
        closeWebDriver();
    }

    void negativeAuthorization(String login, String password) {

        $x("//*[@id='username']").sendKeys(login);
        $x("//*[@id='password']").sendKeys(password);
        $x("//*[@type='submit']").click();

        $x("//div[@role='alert']")
                .shouldHave(text("Неверные учетные данные пользователя").because("Возможно на сайте отсутствует аутентификация"));
    }

    @Tag("selenide-ui")
    @Test
    void negativeLogin() {
        negativeAuthorization(invalidLogin, validPassword);
    }

    @Tag("selenide-ui")
    @Test
    void negativePassword() {
        negativeAuthorization(validLogin, invalidPassword);
    }
}
