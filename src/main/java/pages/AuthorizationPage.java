package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class AuthorizationPage {

    SelenideElement
            usernameForm = $x("//*[@id='username']").as("Поле для ввода логина"),
            passwordForm = $x("//*[@id='password']").as("Поле для ввода пароля"),
            signInButton = $x("//*[@type='submit']").as("Кнопка для входа");

    public AuthorizationPage authorizationForm(String username, String password) {
        usernameForm.sendKeys(username);
        passwordForm.sendKeys(password);
        signInButton.click();
        return this;
    }
}
