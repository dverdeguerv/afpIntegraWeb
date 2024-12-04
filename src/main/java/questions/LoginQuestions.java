package questions;


import net.serenitybdd.screenplay.Question;
import ui.CookiesPage;


public class LoginQuestions {
    public static Question<String> ValidateMessage() {
        return actor -> CookiesPage.MESSAGE_WELCOME_LOGIN.resolveFor(actor).waitUntilVisible().getText().trim();
    }

    public static Question<String> ValidateMessageFieldUser() {
        return actor -> CookiesPage.FIELD_INVALID_MESSAGE_USER.resolveFor(actor).waitUntilVisible().getText().trim();

    }
    public static Question<String> ValidateMessageModalUser() {
        return actor -> CookiesPage.FIELD_INVALID_MESSAGE_MODAL_USER.resolveFor(actor).waitUntilVisible().getText().trim();

    }
    public static Question<String> ValidateMessageFieldPassword() {
        return actor -> CookiesPage.FIELD_INVALID_MESSAGE_PASSWORD.resolveFor(actor).waitUntilVisible().getText().trim();

    }
    public static Question<String> ValidateMessageAlertPassword() {
        return actor -> CookiesPage.ALERT_INVALID_MESSAGE_PASSWORD.resolveFor(actor).waitUntilVisible().getText().trim();

    }
}
