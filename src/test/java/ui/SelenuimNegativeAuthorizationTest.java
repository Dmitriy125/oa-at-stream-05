package ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

public class SelenuimNegativeAuthorizationTest {

    String validLogin = "admin";
    String validPassword = "secret123";
    String invalidLogin = "admi";
    String invalidPassword = "secret12";

    WebDriver driver;

    @BeforeEach
    void authorization() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8080/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
