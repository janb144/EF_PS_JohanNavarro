package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Arma la transferencia completa: abre el Spinner, toca al beneficiario,
 * escribe el monto y le da "Transferir". El Spinner de Android se maneja
 * igual que el desplegable de empresa en el módulo de servicios: primero
 * se abre y luego se toca la opción que aparece en la lista emergente.
 */
public class TransferirDinero implements Task {

    private final double monto;
    private final String beneficiario;

    public TransferirDinero(double monto, String beneficiario) {
        this.monto = monto;
        this.beneficiario = beneficiario;
    }

    public static TransferirDinero elMonto(double monto, String beneficiario) {
        return new TransferirDinero(monto, beneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TransferenciaScreen.spinnerBeneficiario),
                WaitUntil.the(TransferenciaScreen.opcionBeneficiario(beneficiario), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(TransferenciaScreen.opcionBeneficiario(beneficiario)),
                Enter.theValue(String.valueOf(monto)).into(TransferenciaScreen.campoMonto),
                OcultarTeclado.siEstaAbierto(),
                Click.on(TransferenciaScreen.botonTransferir)
        );
    }
}
