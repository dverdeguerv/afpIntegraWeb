package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

public class SwitchToLastTab implements Task {


    public static SwitchToLastTab now() {
        return Tasks.instrumented(SwitchToLastTab.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Get all window handles
        List<String> handles = new ArrayList<>(driver.getWindowHandles());

        // Switch to the last tab
        driver.switchTo().window(handles.get(handles.size() - 1));
    }




}
