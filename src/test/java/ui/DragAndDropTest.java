package ui;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;

public class DragAndDropTest {

    SelenideElement cardGood = $x("//*[@draggable='true']");
    SelenideElement cart = $x("//button[@id='open-cart-btn']");


    @BeforeEach
    void dataPreparationAndAuthorization() {

        open("http://localhost:8080/login");
        $x("//*[@id='username']").sendKeys("admin");
        $x("//*[@id='password']").sendKeys("secret123");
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
