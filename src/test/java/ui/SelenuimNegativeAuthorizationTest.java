package ui;

import config.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static config.ConfigReader.CONFIG;
import static org.assertj.core.api.Assertions.assertThat;

public class SelenuimNegativeAuthorizationTest {

    String validLogin = CONFIG.login();
    String validPassword = CONFIG.password();
    String invalidLogin = "admi";
    String invalidPassword = "secret12";

    WebDriver driver;

    @BeforeEach
    void authorization() {

        ConfigReader.printConfig();

        driver = new ChromeDriver();
        driver.get(CONFIG.baseUrl());
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(CONFIG.timeout()));
    }


    @AfterEach
    void teardown() {
        driver.quit();
    }

    void negativeAuthorization(String login, String password) {
        driver.findElement(By.xpath("//*[@id='username']")).sendKeys(login);
        driver.findElement(By.xpath("//*[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//*[@type='submit']")).click();

        assertThat(driver.findElement(By.xpath("//div[@role='alert']"))
                .getText())
                .as("Возможно на сайте отсутствует аутентификация")
                .isEqualTo("Неверные учетные данные пользователя");
    }

    @Tag("selenium-ui")
    @Test
    void negativeLogin() {
        negativeAuthorization(invalidLogin, validPassword);
    }

    @Tag("selenium-ui")
    @Test
    void negativePassword() {
        negativeAuthorization(validLogin, invalidPassword);
    }
}
