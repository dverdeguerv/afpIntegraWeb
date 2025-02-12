package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.WebDriver;
import java.util.ArrayList;

public class SwitchToNewTab implements Task {

    public static SwitchToNewTab now() {
        return Tasks.instrumented(SwitchToNewTab.class);
    }

    @Override
    @Step("Cambiar a la nueva pestaña")
    public <T extends Actor> void performAs(T actor) {

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            actor.attemptsTo(Switch.toWindow(tabs.get(1)));
        }
    }
}