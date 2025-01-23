package questions;


import net.serenitybdd.screenplay.Question;
import ui.ResetPasswordPage;


public class ResetPasswordQuestions {
    public static Question<String> ValidateMessageConfirmation() {
        return actor -> normalizeText(ResetPasswordPage.MESSAGE_EMAIL_VERIFICATION.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private static String normalizeText(String text) {
        return text.replaceAll("\\s+", " ").trim();
    }

    public static Question<String> ValidateMessageConfirmationEmail() {
        return actor -> ResetPasswordPage.MESSAGE_HAPPY_VERIFICATION_EMAIL.resolveFor(actor).waitUntilVisible().getText().trim();
    }
}
