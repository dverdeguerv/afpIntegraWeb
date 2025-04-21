package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class WaitFor implements Task  {
    private final int seconds;

    public WaitFor(int seconds) {
        this.seconds = seconds;
    }

    public static WaitFor seconds(int seconds) {
        return instrumented(WaitFor.class, seconds);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(seconds * 1000L); // Convertir segundos a milisegundos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restaurar el estado de interrupción
            throw new RuntimeException("La espera fue interrumpida", e);
        }
    }
}
