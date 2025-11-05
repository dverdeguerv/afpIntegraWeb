package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

public class DuplicateTab implements Task {


    public static DuplicateTab now() {
        return Tasks.instrumented(DuplicateTab.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        String currentUrl = driver.getCurrentUrl();

        // Open a new tab with the same URL
        ((JavascriptExecutor) driver).executeScript("window.open('" + currentUrl + "', '_blank');");

        // Switch focus to the new tab
        //List<String> handles = new ArrayList<>(driver.getWindowHandles());


    }

}
