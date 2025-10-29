package ui;

import net.serenitybdd.screenplay.targets.Target;

public class Withdraw4UITPage {

    public static final Target MODAL = Target.the("Modal")
            .locatedBy("//body[contains(@class, 'Modal_isOpenModal')]//div[contains(@class,'IsOpen')]");



}
