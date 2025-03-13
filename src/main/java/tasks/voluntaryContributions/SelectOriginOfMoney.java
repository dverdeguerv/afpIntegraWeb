package tasks.voluntaryContributions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import tasks.common.ClickElement;
import tasks.common.EnterText;
import ui.VoluntaryContributionsPage;

public class SelectOriginOfMoney implements Task {

    private final String valorOrigen;

    public SelectOriginOfMoney(String valorOrigen) {
        this.valorOrigen = valorOrigen;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String[] origenes = valorOrigen.split(",");

        for (int i = 0; i < origenes.length; i++) {
            String[] partes = origenes[i].split("-");
            String tipoOrigen = partes[0].trim();
            String banco = partes[1].trim();

            // Seleccionar el tipo de origen
            actor.attemptsTo(
                    ClickElement.on(VoluntaryContributionsPage.ORIGIN_SELECT, true, String.valueOf(i + 1)),
                    ClickElement.on(VoluntaryContributionsPage.ORIGINOPTIONS_ITEM, true, tipoOrigen, String.valueOf(i + 1))
            );

            // Ingresar el banco
            actor.attemptsTo(
                    EnterText.into(VoluntaryContributionsPage.BANK_INPUT.of(String.valueOf(i + 1)), banco)
            );

            // Hacer clic en "Agregar otro" si es necesario
            if (i < origenes.length - 1) {
                actor.attemptsTo(
                        ClickElement.on(VoluntaryContributionsPage.ADD_OTHER_BUTTON, true)
                );
            }
        }
    }

    public static SelectOriginOfMoney withValues(String valorOrigen) {
        return new SelectOriginOfMoney(valorOrigen);
    }
}