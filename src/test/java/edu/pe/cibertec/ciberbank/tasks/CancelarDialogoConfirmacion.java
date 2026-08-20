package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CancelarDialogoConfirmacion implements Task {

    public static CancelarDialogoConfirmacion ahora() {
        return new CancelarDialogoConfirmacion();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ConfirmacionScreen.botonCancelar, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConfirmacionScreen.botonCancelar)
        );
    }
}
