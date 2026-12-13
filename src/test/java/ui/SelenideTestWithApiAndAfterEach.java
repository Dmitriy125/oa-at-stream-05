package ui;

import config.ConfigReader;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.AuthorizationPage;


import static api.DataHelper.addGood;
import static api.DataHelper.deleteGood;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;
import static config.ConfigReader.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SelenideTestWithApiAndAfterEach extends BaseTest  {



    String nameGoodFirst = getGoodName();
    String nameGoodSecond = getGoodName();
    String nameGoodThird = getGoodName();
    String priceGoodFirst = String.valueOf(getGoodPrice());
    String priceGoodSecond = String.valueOf(getGoodPrice());
    String priceGoodThird = String.valueOf(getGoodPrice());
    String createGoodIdFirst;
    String createGoodIdSecond;
    String createGoodIdThird;
    String totalAmount;

    @BeforeEach
    void dataPreparationAndAuthorization() {

        ConfigReader.printConfig();

        Response response = addGood(nameGoodFirst, Double.parseDouble(priceGoodFirst));
        createGoodIdFirst = response.path("data.id").toString();

        Response response2 = addGood(nameGoodSecond, Double.parseDouble(priceGoodSecond));
        createGoodIdSecond = response2.path("data.id").toString();

        Response response3 = addGood(nameGoodThird, Double.parseDouble(priceGoodThird));
        createGoodIdThird = response3.path("data.id").toString();

        totalAmount = String.valueOf(Double.parseDouble(priceGoodFirst) + Double.parseDouble(priceGoodSecond) + Double.parseDouble(priceGoodThird));

        open(CONFIG.baseUrl());
        authorizationPage
                .authorizationForm(CONFIG.login(),CONFIG.password());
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

        adminPanelPage.movingFromAdminPageToMainPage();

        mainPage.addToCartButton(createGoodIdFirst);
        mainPage.addToCartButton(createGoodIdSecond);
        mainPage.addToCartButton(createGoodIdThird);

        mainPage.clickCartButton();

        mainPage.cartPopup.makeOrder();

        mainPageAssert.orderInformation();
    }

    @Tag("selenide-ui")
    @Test
    void correctTotalAmount() {

        adminPanelPage.movingFromAdminPageToMainPage();

        mainPage.addToCartButton(createGoodIdFirst);
        mainPage.addToCartButton(createGoodIdSecond);
        mainPage.addToCartButton(createGoodIdThird);

        mainPage.clickCartButton();

        mainPageAssert.checkCalculationTotalPrice(totalAmount);
    }
}
