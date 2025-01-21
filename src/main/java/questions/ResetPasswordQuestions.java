package questions;


import net.serenitybdd.screenplay.Question;
import ui.ResetPasswordPage;


public class ResetPasswordQuestions {
    public static Question<String> ValidateMessageConfirmation() {
        return actor -> ResetPasswordPage.MESSAGE_EMAIL_VERIFICATION.resolveFor(actor).waitUntilVisible().getText().trim();
    }


}
