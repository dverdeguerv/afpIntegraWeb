package tasks.login;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.model.environment.ConfiguredEnvironment;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.model.util.EnvironmentVariables;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PrincipalUrl implements Task {

    private final String PrincipalUrl;
    private final EnvironmentVariables environmentVariables;

    public PrincipalUrl(String PrincipalUrl) {
        this.PrincipalUrl = PrincipalUrl;
        this.environmentVariables = ConfiguredEnvironment.getEnvironmentVariables();
    }


    public static Task CambioAFP() {
        String PrincipalUrl = "principal.url";
        return instrumented(PrincipalUrl.class, PrincipalUrl);
    }

    @Override
    @Step("{0} Inicia la página #url")
    public <T extends Actor> void performAs(T actor) {

        String targetUrl = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(PrincipalUrl);

        if (targetUrl == null) {
            throw new IllegalArgumentException("URL not found in environment variables: " + PrincipalUrl);
        } else {
            actor.attemptsTo(Open.url(targetUrl));
        }
    }
}