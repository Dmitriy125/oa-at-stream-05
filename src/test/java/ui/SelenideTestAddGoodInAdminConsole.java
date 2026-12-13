package ui;

import api.DataHelper;
import com.codeborne.selenide.SelenideElement;
import com.fasterxml.jackson.databind.ser.Serializers;
import config.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static config.ConfigReader.*;

public class SelenideTestAddGoodInAdminConsole extends BaseTest {

    String modifyId;
    String nameGoodCreate = getGoodName();
    String priceGoodCreate = String.valueOf(getGoodPrice());
    String nameGoodModify = getGoodName();
    String priceGoodModify = String.valueOf(getGoodPrice());

    @BeforeEach
    void dataPreparationAndAuthorization() {

        ConfigReader.printConfig();

        open(CONFIG.baseUrl());
        authorizationPage
                .authorizationForm(CONFIG.login(),CONFIG.password());
    }

    @AfterEach
    void teardown() {
        closeWebDriver();
    }

    @Tag("selenide-ui")
    @Test
    void addGoodInAdminConsole() {

        adminPanelPage.createNewGood(nameGoodCreate, Double.valueOf(priceGoodCreate));

        adminPanelPageAssert.checkCreateGood();
    }

    @Tag("selenide-ui")
    @Test
    void modifyGoodInAdminConsole() {

        String modifyGoodId = adminPanelPage.checkGoodId();

        adminPanelPage.updateGoodById(modifyGoodId, nameGoodModify, Double.valueOf(priceGoodModify))
                        .movingFromAdminPageToMainPage();

        CONFIG.timeout();

        mainPageAssert.checkUpdateGood(modifyGoodId,nameGoodModify,priceGoodModify);
    }
}
