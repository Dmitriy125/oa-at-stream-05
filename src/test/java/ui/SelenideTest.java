package ui;

import api.DataHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import config.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;


import static api.DataHelper.addGood;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static config.ConfigReader.*;


public class SelenideTest {

    String goodName = getGoodName();
    String goodPrice = String.valueOf(getGoodPrice());

    @BeforeEach
    void authorization() {

        ConfigReader.printConfig();

        open(CONFIG.baseUrl());
        $x("//*[@id='username']").sendKeys(CONFIG.login());
        $x("//*[@id='password']").sendKeys(CONFIG.password());
        $x("//*[@type='submit']").click();
    }

    @AfterEach
    void teardown() {
        closeWebDriver();
    }

    @Tag("selenide-ui")
    @Test
    void addAndMappingGoodSelenide() {
        $x("//*[@id='n-name']").sendKeys(goodName);
        $x("//*[@id='n-price']").sendKeys(goodPrice);
        $x("//*[@id='add-btn']").click();


        $x("//div[@id='toast-container']//div[contains(text(), 'Товар успешно добавлен!')]")
                .shouldBe(visible)
                .shouldHave(text("Товар успешно добавлен!").because("Товар не был добавлен"));

        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        $x("//div[@data-name='" + goodName + "' and @data-price='" + goodPrice + "']")
                .should(exist.because("Созданный товар не найден"));
    }

    @Tag("selenide-ui")
    @Test
    void addGoodToCartSelenide() {
        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        SelenideElement button = $x("//*[@id='products-list']//button[@data-action='add-to-cart']");
        String dataName = button.getAttribute("data-name");
        String dataPrice = button.getAttribute("data-price") + " ₽";
        button.click();

        $x("//div[@id='toast-container']//div[contains(text(), 'добавлен в корзину') and contains(text(), '" + dataName + "')]")
                .should(exist.because("Товар " + dataName + " не был добавлен в корзину"));

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("Количество товаров в корзине не равно 1"));

        $x("//*[@id='open-cart-btn']").click();

        $x("//*[@id='cart-items']//b")
                .shouldHave(exactText(dataName).because("В корзине лежит не тот товар, который был добавлен в корзину"));

        $x("//div[@id='cart-items']//div[contains(@style, 'text-align:right')]")
                .shouldHave(exactText(dataPrice).because("Сумма товара отличается от " + dataPrice));
    }

    @Tag("selenide-ui")
    @Test
    void saveGoodsAfterUpdateSelenide() {
        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        SelenideElement button = $x("//*[@id='products-list']//button[@data-action='add-to-cart']");
        String dataName = button.getAttribute("data-name");
        String dataPrice = button.getAttribute("data-price") + " ₽";
        button.click();

        $x("//div[@id='toast-container']//div[contains(text(), 'добавлен в корзину') and contains(text(), '" + dataName + "')]")
                .should(exist.because("Товар " + dataName + " не был добавлен в корзину"));

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("Количество товаров в корзине не равно 1"));

        $x("//*[@id='open-cart-btn']").click();

        $x("//*[@id='cart-items']//b")
                .shouldHave(exactText(dataName).because("В корзине лежит не тот товар, который был добавлен в корзину"));

        $x("//div[@id='cart-items']//div[contains(@style, 'text-align:right')]")
                .shouldHave(exactText(dataPrice).because("Сумма товара отличается от " + dataPrice));

        refresh();

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("После обновления страницы корзина обнулилась"));
    }

    @Tag("selenide-ui")
    @Test
    void placingOrderMoreThan300() {

        String nameGood = getGoodName();
        double priceGood = 102;
        int actualPriceGood = (int) priceGood;

        addGood(nameGood, actualPriceGood);

        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        SelenideElement stepUpButton = $x("//div[@data-name='" + nameGood + "' and @data-price='" + actualPriceGood + "']//button[@data-step='1']");
        stepUpButton.click();
        stepUpButton.click();

        $x("//div[@data-name='" + nameGood + "' and @data-price='" + actualPriceGood + "']//button[@data-action='add-to-cart']").click();
        $x("//*[@id='open-cart-btn']").click();

        $x("//span[@id='total-price']")
                .shouldHave(exactText(String.valueOf(actualPriceGood * 3))
                        .because("Неверное кол-во товаров или их сумма"));

        $x("//button[@id='makeOrder']").click();

        Alert activeAlert = Selenide.switchTo().alert();
        activeAlert.accept();
    }
}
