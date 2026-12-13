package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {

    SelenideElement
            cartButton = $x("//button[@id='open-cart-btn']").as("Кнопка 'Корзина'"),
            totalPrice = $x("//span[@id='total-price']").as("Отображение общей суммы в корзине");


    ElementsCollection
    goodsCardList = $$x("//*[contains(@id, 'card-')]").as("Список карточек товара"),
    addToCartButtonList = $$x("//button[@data-action='add-to-cart']").as("Список кнопок 'В корзину' у товаров");

    public void addToCartButton(String id) {
       addToCartButtonList.find(attribute("data-id", id)).click();
    }

    public MainPage clickCartButton() {
        cartButton.hover().click();
        return this;
    }

    public CartPopup cartPopup = new MainPage.CartPopup();

    public static class CartPopup {

        SelenideElement
            makeOrderButton = $x("//button[@id='makeOrder']").as("Кнопка 'Оформить заказ'"),
            additionalOrderPopup = $x("//div[text()[contains(., 'Заказ принят в обработку!')]]").as("Всплывающее окно с надписью 'Заказ принят в обработку!'"),
            additionalOrderMainPage = $x("//h1[@id='main-title']").as("Запись на главном экране 'Заказ успешно оформлен!'");

        public void makeOrder() {
            makeOrderButton.hover().click();
        }
    }
}

