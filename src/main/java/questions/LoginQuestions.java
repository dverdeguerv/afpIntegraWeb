package questions;

import net.serenitybdd.screenplay.Question;
import ui.CookiesPage;
import ui.LoginPage;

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

    public static Question<String> ValidateMessagedos() {
        return actor -> LoginPage.MENSAJE_PASSWORD_ERROR.resolveFor(actor).waitUntilVisible().getText().trim();
    }

}
