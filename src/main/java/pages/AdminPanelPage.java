package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class AdminPanelPage {

    private static final String UPDATE_NAME_XPATH = "//input[@id='nm-%s']";
    private static final String UPDATE_PRICE_XPATH = "//input[@id='pr-%s']";
    private static final String UPDATE_BUTTON_XPATH = "//button[@data-action='update' and @data-id='%s']";

    SelenideElement
        returnToMainPage = $x("//a[@href='/' and text()='Вернуться на сайт']").as("Кнопка 'Вернуться на сайт'"),
        nameGoodForm = $x("//input[@id='n-name']").as("Поле для ввода названия товара"),
        priceGoodForm = $x("//input[@id='n-price']").as("Поле для ввода цены товара"),
        createGoodButton = $x("//button[@id='add-btn']").as("Кнопка 'Создать' новый товар"),
        goodAddAcceptPopup = $x("//div[text()[contains(., 'Товар успешно добавлен!')]]").as("Всплывающее окно с текстом 'Товар успешно добавлен!'");

    ElementsCollection
            modifyId = $$x("//tbody[@id='tbody']//button[@data-action='update']");

    public MainPage movingFromAdminPageToMainPage() {
        returnToMainPage.hover().click();
        return new MainPage();
    }

    public AdminPanelPage createNewGood(String name, Double price) {
        nameGoodForm.sendKeys(name);
        priceGoodForm.sendKeys(price.toString());
        createGoodButton.click();
        return this;
    }

    public String checkGoodId() {
        return modifyId.first().getAttribute("data-id");
    }

    public SelenideElement nameInput(String id) {
        return $x(String.format(UPDATE_NAME_XPATH, id));
    }

    public SelenideElement priceInput(String id) {
        return $x(String.format(UPDATE_PRICE_XPATH, id));
    }

    public SelenideElement updateButton(String id) {
        return $x(String.format(UPDATE_BUTTON_XPATH, id));
    }

    public AdminPanelPage updateGoodById(String goodId, String newName, Double newPrice) {
        updateButton(goodId).shouldHave(Condition.visible);
        nameInput(goodId).setValue(newName);
        priceInput(goodId).setValue(newPrice.toString());
        updateButton(goodId).click();
        return this;
    }
}
