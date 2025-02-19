package questions;

import net.serenitybdd.screenplay.Question;
import ui.ChangeFundPage;

public class ChangeFundQuestions {

    public static Question<String> ValidateMessage(String expectedText) {
        return actor -> ChangeFundPage.H5_LABEL.of(expectedText).resolveFor(actor).waitUntilVisible().getText().trim();
    }

    public static Question<String> ValidateMessageChangeFund(String expectedText) {
        return actor -> ChangeFundPage.LBL_MESSAGE_CHANGE_FUND.of(expectedText).resolveFor(actor).waitUntilVisible().getText().trim();
    }
}