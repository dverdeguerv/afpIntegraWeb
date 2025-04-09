package tasks.resetPassword;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

public class SwitchToTab implements Task {
    private final int tabIndex;

    public SwitchToTab(int tabIndex) {
        this.tabIndex = tabIndex;
    }

    public static SwitchToTab to(int tabIndex) {
        return Tasks.instrumented(SwitchToTab.class, tabIndex);
    }

    @Override
    @Step("Cambiar a la pestaña número {0}")
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > tabIndex) {
            actor.attemptsTo(Switch.toWindow(tabs.get(tabIndex)));
        } else {
            throw new IllegalStateException("No hay suficientes pestañas abiertas para cambiar a la pestaña número " + tabIndex);
        }
    }
}