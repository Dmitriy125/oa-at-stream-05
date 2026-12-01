package ui;

import api.DataHelper;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;


import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;


public class SelenideTest {

    String goodName = DataHelper.randomString(10);
    Integer goodPrice = DataHelper.generateRandomInteger();

    @BeforeEach
    void authorization() {
        open("http://localhost:8080/login");
        $x("//*[@id='username']").sendKeys("admin");
        $x("//*[@id='password']").sendKeys("secret123");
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
        $x("//*[@id='n-price']").sendKeys(goodPrice.toString());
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
        String goodName = button.getAttribute("data-name");
        String goodPrice = button.getAttribute("data-price") + " ₽";
        button.click();

        $x("//div[@id='toast-container']//div[contains(text(), 'добавлен в корзину') and contains(text(), '" + goodName + "')]")
                .should(exist.because("Товар " + goodName + " не был добавлен в корзину"));

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("Количество товаров в корзине не равно 1"));

        $x("//*[@id='open-cart-btn']").click();

        $x("//*[@id='cart-items']//b")
                .shouldHave(exactText(goodName).because("В корзине лежит не тот товар, который был добавлен в корзину"));

        $x("//div[@id='cart-items']//div[contains(@style, 'text-align:right')]")
                .shouldHave(exactText(goodPrice).because("Сумма товара отличается от " + goodPrice));
    }

    @Tag("selenide-ui")
    @Test
    void saveGoodsAfterUpdateSelenide() {
        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        SelenideElement button = $x("//*[@id='products-list']//button[@data-action='add-to-cart']");
        String goodName = button.getAttribute("data-name");
        String goodPrice = button.getAttribute("data-price") + " ₽";
        button.click();

        $x("//div[@id='toast-container']//div[contains(text(), 'добавлен в корзину') and contains(text(), '" + goodName + "')]")
                .should(exist.because("Товар " + goodName + " не был добавлен в корзину"));

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("Количество товаров в корзине не равно 1"));

        $x("//*[@id='open-cart-btn']").click();

        $x("//*[@id='cart-items']//b")
                .shouldHave(exactText(goodName).because("В корзине лежит не тот товар, который был добавлен в корзину"));

        $x("//div[@id='cart-items']//div[contains(@style, 'text-align:right')]")
                .shouldHave(exactText(goodPrice).because("Сумма товара отличается от " + goodPrice));

        refresh();

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("После обновления страницы корзина обнулилась"));
    }

    @Tag("selenide-ui")
    @Test
    void placingOrderMoreThan300() {

        String nameGood = DataHelper.randomString(7);
        double priceGood = 102;
        int actualPriceGood = (int) priceGood;

        DataHelper.addGood(nameGood, priceGood);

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
