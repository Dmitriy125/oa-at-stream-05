package ui;

import api.DataHelper;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import config.ConfigReader;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;


import static api.DataHelper.addGood;
import static api.DataHelper.deleteGood;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;
import static config.ConfigReader.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SelenideTestWithApiAndAfterEach {

    String nameGoodFirst = getGoodName();
    String nameGoodSecond = getGoodName();
    String nameGoodThird = getGoodName();
    String priceGoodFirst = String.valueOf(getGoodPrice());
    String priceGoodSecond = String.valueOf(getGoodPrice());
    String priceGoodThird = String.valueOf(getGoodPrice());
    String createGoodIdFirst;
    String createGoodIdSecond;
    String createGoodIdThird;


    @BeforeEach
    void dataPreparationAndAuthorization() {

        ConfigReader.printConfig();

        Response response = addGood(nameGoodFirst, Double.parseDouble(priceGoodFirst));
        createGoodIdFirst = response.path("data.id").toString();

        Response response2 = addGood(nameGoodSecond, Double.parseDouble(priceGoodSecond));
        createGoodIdSecond = response2.path("data.id").toString();

        Response response3 = addGood(nameGoodThird, Double.parseDouble(priceGoodThird));
        createGoodIdThird = response3.path("data.id").toString();

        open(CONFIG.baseUrl());
        $x("//*[@id='username']").sendKeys(CONFIG.login());
        $x("//*[@id='password']").sendKeys(CONFIG.password());
        $x("//*[@type='submit']").click();
    }

    @AfterEach
    void teardown() {
        deleteGood(createGoodIdFirst);
        deleteGood(createGoodIdSecond);
        deleteGood(createGoodIdThird);

        closeWebDriver();
    }

    @Tag("selenide-ui")
    @Test
    void ProcessingOfThreeOrders() {

        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        $x("//button[@data-id='" + createGoodIdFirst + "'][contains(text(), 'В корзину')]").click();
        $x("//button[@data-id='" + createGoodIdSecond + "'][contains(text(), 'В корзину')]").click();
        $x("//button[@data-id='" + createGoodIdThird + "'][contains(text(), 'В корзину')]").click();

        $x("//*[@id='open-cart-btn']").click();

        String totalAmount = $x("//span[@id='total-price']").getText();
        double totalPrice = Double.parseDouble(totalAmount);

        assertThat(totalPrice).isLessThan(300);

        $x("//button[@id='makeOrder']").click();

        $x("//h1[@id='main-title']").shouldHave(exactText("Заказ успешно оформлен!").because("Заказ не оформлен"));

        $x("//div[text()[contains(., 'Заказ принят в обработку!')]]").shouldHave(exactText("Заказ принят в обработку!").because("Дополнительная плашка об обработке заказа не отобразилась"));
    }

    @Tag("selenide-ui")
    @Test
    void correctTotalAmount() {

        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        $x("//button[@data-id='" + createGoodIdFirst + "'][contains(text(), 'В корзину')]").click();
        $x("//button[@data-id='" + createGoodIdSecond + "'][contains(text(), 'В корзину')]").click();
        $x("//button[@data-id='" + createGoodIdThird + "'][contains(text(), 'В корзину')]").click();

        $x("//*[@id='open-cart-btn']").click();

        String totalAmount = $x("//span[@id='total-price']").getText();
        double totalPrice = Double.parseDouble(totalAmount);

        ElementsCollection priceElement = $$x("//div[@id='cart-items']//div[contains(text(), '₽')]");
        priceElement.shouldHave(CollectionCondition.size(3));

        double expectedAmount = priceElement.texts().stream()
                .map(text -> text.replace("₽", "")
                        .replaceAll("\\s+", ""))
                .mapToDouble(Double::parseDouble)
                .sum();

        assertThat(totalPrice)
                .as("Сумма в корзине высчитывается не верно")
                .isEqualTo(expectedAmount);
    }
}
