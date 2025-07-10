package tasks.outlook;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.waits.WaitUntil;
import questions.ElementVisible;
import tasks.common.ClickElement;
import tasks.common.WaitFor;
import ui.LoginPage;
import ui.OutlookPage;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static ui.OutlookPage.*;

public class SearchFirstEmail implements Task {

    // Método estático para instanciar la tarea
    public static SearchFirstEmail now() {
        return instrumented(SearchFirstEmail.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Capturar la fecha y hora del primer correo en la bandeja de entrada
        actor.attemptsTo(
                WaitUntil.the(DATE_FISRT_MAIL, WebElementStateMatchers.isVisible()).forNoMoreThan(20).seconds()
        );
        String fechaHora_principal = Attribute.of(DATE_FISRT_MAIL).named("title").answeredBy(actor);

        // Ir a la carpeta de correo no deseado
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(FILE_OPCIONS, false),
                ClickElement.on(FILE_OPCIONS_ITEM, false, "Correo no deseado"),
                WaitFor.seconds(5)
        );

        // Intentar capturar la fecha del primer correo en spam si está visible
        boolean reciente_en_bandeja_de_entrada = true; // Por defecto

        try {
            actor.attemptsTo(
                    WaitUntil.the(DATE_FISRT_MAIL, WebElementStateMatchers.isVisible()).forNoMoreThan(5).seconds()
            );

            String fechaHora_spam = Attribute.of(DATE_FISRT_MAIL).named("title").answeredBy(actor);

            LocalDateTime fechaPrincipal = parseFechaHora(fechaHora_principal);
            LocalDateTime fechaSpam = parseFechaHora(fechaHora_spam);

            reciente_en_bandeja_de_entrada = fechaPrincipal.isAfter(fechaSpam);

        } catch (Exception e) {
            // No hay correos en spam o no se pudo obtener la fecha
          //  reciente_en_bandeja_de_entrada = true;
        }

        // Si el correo más reciente está en la bandeja de entrada, volver a ella
        if (reciente_en_bandeja_de_entrada) {
            theActorInTheSpotlight().attemptsTo(
                    ClickElement.on(FILE_OPCIONS, false),
                    ClickElement.on(FILE_OPCIONS_ITEM, false, "Bandeja de entrada")
            );
        }

        // Hacer clic en el primer correo visible
        theActorInTheSpotlight().attemptsTo(
                ClickElement.on(DATE_FISRT_MAIL, false)
        );
    }


    public static LocalDateTime parseFechaHora(String horaTexto) {
        LocalDate hoy = LocalDate.now();
        if (horaTexto.matches("^[a-zA-ZáéíóúÁÉÍÓÚ]{3} \\d{2}:\\d{2}$")) {
            // Ejemplo: "Mié 13:07"
            String[] partes = horaTexto.split(" ");
            String diaStr = partes[0].substring(0, 3).toLowerCase(Locale.ROOT);
            String horaStr = partes[1];
            Map<String, DayOfWeek> dias = Map.of(
                    "lun", DayOfWeek.MONDAY,
                    "mar", DayOfWeek.TUESDAY,
                    "mié", DayOfWeek.WEDNESDAY,
                    "jue", DayOfWeek.THURSDAY,
                    "vie", DayOfWeek.FRIDAY,
                    "sáb", DayOfWeek.SATURDAY,
                    "dom", DayOfWeek.SUNDAY
            );
            DayOfWeek dia = dias.get(diaStr);
            int diasDiferencia = (7 + hoy.getDayOfWeek().getValue() - dia.getValue()) % 7;
            LocalDate fecha = hoy.minusDays(diasDiferencia);
            LocalTime hora = LocalTime.parse(horaStr);
            return LocalDateTime.of(fecha, hora);
        } else if (horaTexto.matches("^\\d{2}:\\d{2}$")) {
            // Ejemplo: "13:06"
            LocalTime hora = LocalTime.parse(horaTexto);
            return LocalDateTime.of(hoy, hora);
        } else if (horaTexto.matches("^[a-zA-ZáéíóúÁÉÍÓÚ]{3} \\d{2}/\\d{2}$")) {
            // Ejemplo: "jue 03/07"
            String[] partes = horaTexto.split(" ");
            String fechaStr = partes[1]; // "03/07"
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM");
            LocalDate fecha = LocalDate.parse(fechaStr, formatter)
                    .withYear(hoy.getYear());
            return LocalDateTime.of(fecha, LocalTime.MIDNIGHT);
        } else if (horaTexto.matches("^\\d{2}/\\d{2}/\\d{4}$")) {
            // Ejemplo: "14/05/2025"
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(horaTexto, formatter);
            return LocalDateTime.of(fecha, LocalTime.MIDNIGHT);
        } else {
            throw new IllegalArgumentException("Formato no soportado: " + horaTexto);
        }
    }

}