package questions;

import net.serenitybdd.screenplay.Question;
import ui.ChangeFundPage;

public class ChangeFundQuestions {

    public static Question<String> ValidateMessage(String expectedText) {
        return actor -> ChangeFundPage.H5_LABEL.of(expectedText).resolveFor(actor).waitUntilVisible().getText().trim();
    }
}