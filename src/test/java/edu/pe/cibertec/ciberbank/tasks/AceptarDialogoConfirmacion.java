package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AceptarDialogoConfirmacion implements Task {

    public static AceptarDialogoConfirmacion ahora() {
        return new AceptarDialogoConfirmacion();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ConfirmacionScreen.botonAceptar, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConfirmacionScreen.botonAceptar)
        );
    }
}
