package tasks.common;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.Keys;

public class PressKey implements Task {

    private final Target target;
    private final Keys key;

    public PressKey(Target target, Keys key) {
        this.target = target;
        this.key = key;
    }

    public static PressKey on(Target target, Keys key) {
        return new PressKey(target, key);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.keyValues(key).into(target)
        );
    }
}
