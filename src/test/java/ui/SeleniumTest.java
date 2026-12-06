package ui;

import api.DataHelper;
import config.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Random;

import static config.ConfigReader.*;
import static org.assertj.core.api.Assertions.assertThat;

public class SeleniumTest {
    String goodName = getGoodName();
    String goodPrice = String.valueOf(getGoodPrice());

    WebDriver driver;
    @BeforeEach
    void authorization() {

        ConfigReader.printConfig();

        driver = new ChromeDriver();
        driver.get(CONFIG.baseUrl());
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(CONFIG.timeout()));
        driver.findElement(By.xpath("//*[@id='username']")).sendKeys(CONFIG.login());
        driver.findElement(By.xpath("//*[@id='password']")).sendKeys(CONFIG.password());
        driver.findElement(By.xpath("//*[@type='submit']")).click();
    }


    @AfterEach
    void teardown() {
        driver.quit();
    }

    @Tag("selenium-ui")
    @Test
    void addAndMappingGood(){
        driver.findElement(By.xpath("//*[@id='n-name']")).sendKeys(goodName);
        driver.findElement(By.xpath("//*[@id='n-price']")).sendKeys(goodPrice);
        driver.findElement(By.xpath("//*[@id='add-btn']")).click();


        assertThat(driver.findElement(By.xpath("//div[@id='toast-container']//div[contains(text(), 'Товар успешно добавлен!')]"))
                .getText())
                .as("Товар не был добавлен")
                .isEqualTo("Товар успешно добавлен!");

        driver.findElement(By.xpath("//a[@href='/' and text()='Вернуться на сайт']")).click();



        assertThat(driver.findElement(By.xpath("//div[@data-name='" + goodName + "' and @data-price='" + goodPrice + "']")))
                .as("Созданный товар не найден")
                .isNotNull();
    }

    @Tag("selenium-ui")
    @Test
    void addGoodToCart(){
        driver.findElement(By.xpath("//a[@href='/' and text()='Вернуться на сайт']")).click();

        WebElement button = driver.findElement(By.xpath("//*[@id='products-list']//button[@data-action='add-to-cart']"));
        String goodName = button.getAttribute("data-name");
        String goodPrice = button.getAttribute("data-price") + " ₽";
        button.click();

        assertThat(driver.findElement(By.xpath("//div[@id='toast-container']//div[contains(text(), 'добавлен в корзину') and contains(text(), '" + goodName + "')]")))
                .as("Товар " + goodName + " не был добавлен в корзину")
                        .isNotNull();

        assertThat(driver.findElement(By.xpath("//span[@id='cart-count']")).getText())
                .as("Количество товаров в корзине не равно 1")
                        .isEqualTo("1");

        driver.findElement(By.xpath("//*[@id='open-cart-btn']")).click();

        assertThat(driver.findElement(By.xpath("//*[@id='cart-items']//b")).getText())
                .as("В корзине лежит другой товар")
                .isEqualTo(goodName);

        assertThat(driver.findElement(By.xpath("//div[@id='cart-items']//div[contains(@style, 'text-align:right')]")).getText())
                .as("Сумма товара отличается от " + goodPrice)
                .isEqualTo(goodPrice);
    }

    @Tag("selenium-ui")
    @Test
    void saveGoodsAfterUpdate() {
        driver.findElement(By.xpath("//a[@href='/' and text()='Вернуться на сайт']")).click();

        WebElement button = driver.findElement(By.xpath("//*[@id='products-list']//button[@data-action='add-to-cart']"));
        String goodName = button.getAttribute("data-name");
        String goodPrice = button.getAttribute("data-price") + " ₽";
        button.click();

        assertThat(driver.findElement(By.xpath("//div[@id='toast-container']//div[contains(text(), 'добавлен в корзину') and contains(text(), '" + goodName + "')]")))
                .as("Товар " + goodName + " не был добавлен в корзину")
                .isNotNull();

        assertThat(driver.findElement(By.xpath("//span[@id='cart-count']")).getText())
                .as("Количество товаров в корзине не равно 1")
                .isEqualTo("1");

        driver.findElement(By.xpath("//*[@id='open-cart-btn']")).click();

        assertThat(driver.findElement(By.xpath("//*[@id='cart-items']//b")).getText())
                .as("В корзине лежит другой товар или товар отсутсвует")
                .isEqualTo(goodName);

        assertThat(driver.findElement(By.xpath("//div[@id='cart-items']//div[contains(@style, 'text-align:right')]")).getText())
                .as("Сумма товара отличается от " + goodPrice)
                .isEqualTo(goodPrice);

        driver.navigate().refresh();

        assertThat(driver.findElement(By.xpath("//span[@id='cart-count']")).getText())
                .as("После обновления страницы корзина обнулилась")
                .isEqualTo("1");
    }
}
