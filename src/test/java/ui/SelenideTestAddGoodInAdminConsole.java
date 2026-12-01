package ui;

import api.DataHelper;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class SelenideTestAddGoodInAdminConsole {

    String modifyId;
    String nameGoodCreate = DataHelper.randomString(7);
    double priceGoodCreate = DataHelper.generateRandomDouble();
    String nameGoodModify = DataHelper.randomString(7);
    double priceGoodModify = DataHelper.generateRandomDouble();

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

    @Tag("selenide-ui")
    @Test
    void addGoodInAdminConsole() {

        $x("//input[@id='n-name']").sendKeys(nameGoodCreate);
        $x("//input[@id='n-price']").sendKeys(String.valueOf(priceGoodCreate));
        $x("//button[@id='add-btn']").click();

        $x("//div[text()[contains(., 'Товар успешно добавлен!')]]")
                .shouldHave(exactText("Товар успешно добавлен!").because("Товар не добавлен"));
    }

    @Tag("selenide-ui")
    @Test
    void modifyGoodInAdminConsole() {

        modifyId = $x("//tbody[@id='tbody']//td").getText();

        SelenideElement valueName = ($x("//input[@id='nm-" + modifyId + "']"));
        valueName.clear();
        valueName.sendKeys(nameGoodModify);

        SelenideElement valuePrice = ($x("//input[@id='pr-" + modifyId + "']"));
        valuePrice.clear();
        valuePrice.sendKeys(String.valueOf(priceGoodModify));

        $x("//button[@data-action='update' and @data-id='" + modifyId + "']").click();

        $x("//div[@id='toast-container']/div[contains(text(), 'Товар #" + modifyId + " обновлен')]").shouldHave(visible);

        $x("//a[@href='/' and text()='Вернуться на сайт']").click();

        $x("//div[@data-id='" + modifyId + "' and @data-name='" + nameGoodModify + "' and @data-price='" + priceGoodModify + "']")
                .should(exist.because("Отредактированный товар не найден в общем списке"));
    }
}
