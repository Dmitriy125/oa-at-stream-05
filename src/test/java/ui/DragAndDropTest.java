package ui;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;
import config.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;
import static config.ConfigReader.CONFIG;

public class DragAndDropTest {

    SelenideElement cardGood = $x("//*[@draggable='true']");
    SelenideElement cart = $x("//button[@id='open-cart-btn']");


    @BeforeEach
    void dataPreparationAndAuthorization() {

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

    @Test
    void testDragAndDrop() {

        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        cardGood.dragAndDrop(DragAndDropOptions.to(cart));

        $x("//span[@id='cart-count']")
                .shouldHave(exactText("1").because("Товар не отображается в корзине"));
    }
}
