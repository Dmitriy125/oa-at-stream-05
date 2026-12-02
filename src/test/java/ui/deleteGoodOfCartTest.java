package ui;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$x;

public class deleteGoodOfCartTest {

    SelenideElement cardGood = $x("//*[@draggable='true']");
    SelenideElement cart = $x("//button[@id='open-cart-btn']");


    @BeforeEach
    void dataPreparationAndAuthorization() {

        open("http://localhost:8080/login");
        $x("//*[@id='username']").sendKeys("admin");
        $x("//*[@id='password']").sendKeys("secret123");
        $x("//*[@type='submit']").click();
        $x("//a[@href='/' and text()='Вернуться на сайт']").click();
        cardGood.dragAndDrop(DragAndDropOptions.to(cart));
    }

    @AfterEach
    void teardown() {
        closeWebDriver();
    }

    @Test
    void deleteGoodOfCart() {

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("Товар не отображается в корзине"));

        $x("//button[@id='open-cart-btn']").click();
        $x("//button[@data-action='remove']").click();

        $x("//div[@id='cart-items']/p[@id='empty-cart']").shouldHave(exactText("Пусто").because("Корзина не пустая"));
    }
}
