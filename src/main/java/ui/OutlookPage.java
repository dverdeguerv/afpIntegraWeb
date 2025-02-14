package ui;

import net.serenitybdd.screenplay.targets.Target;

public class OutlookPage {
    public static final Target SECURITY_CODE_TEXT = Target.the("")
            .locatedBy("//td[@class='x_code']//div//p");
}
