package pages;

import org.assertj.core.api.AbstractAssert;

import static com.codeborne.selenide.Condition.*;

public class MainPageAssert extends AbstractAssert<MainPageAssert, MainPage> {

    public MainPageAssert(MainPage actual) {
        super(actual, MainPageAssert.class);
    }

    public MainPageAssert orderInformation() {
        actual.cartPopup.additionalOrderPopup.shouldBe(exactText("Заказ принят в обработку!")).should(visible);
        actual.cartPopup.additionalOrderMainPage.shouldBe(exactText("Заказ успешно оформлен!")).should(visible);
        return this;
    }

    public MainPageAssert checkCalculationTotalPrice(String totalAmount) {
        actual.totalPrice.shouldHave(exactText(totalAmount));
        return this;
    }

    public MainPageAssert checkUpdateGood(String id, String name, String price) {
        actual.goodsCardList.findBy(attribute("data-id", id))
                .shouldHave(attribute("data-name", name))
                .shouldHave(attribute("data-price", price));
        return this;
    }
}
