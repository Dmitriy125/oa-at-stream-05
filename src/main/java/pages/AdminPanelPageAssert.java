package pages;

import org.assertj.core.api.AbstractAssert;
import static com.codeborne.selenide.Condition.exactText;

public class AdminPanelPageAssert extends AbstractAssert<AdminPanelPageAssert, AdminPanelPage> {
    public AdminPanelPageAssert(AdminPanelPage actual) {
        super(actual, AdminPanelPageAssert.class);
    }

    public void checkCreateGood() {
        actual.goodAddAcceptPopup.shouldBe(exactText("Товар успешно добавлен!"));
    }
}
