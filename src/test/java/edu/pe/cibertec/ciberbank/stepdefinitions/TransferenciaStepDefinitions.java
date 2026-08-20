package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.AbrirTransferencia;
import edu.pe.cibertec.ciberbank.tasks.AceptarDialogoConfirmacion;
import edu.pe.cibertec.ciberbank.tasks.CerrarSesion;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.TransferirDinero;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.assertj.core.api.Assertions;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/**
 * Pasos de la transferencia. Cada escenario arranca con la sesión de
 * Appium recién sembrada (restart.browser.for.each = scenario en
 * serenity.conf), así que "Jaime inició sesión" siempre parte de datos
 * limpios sin necesidad de limpiarlos a mano.
 */
public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaElEscenario() {
        // Deja el escenario listo aunque este runner se ejecute solo,
        // sin depender de que otra clase de steps haya montado el stage.
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraElEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} inició sesión con el usuario {string}")
    public void que_inicio_sesion_con_el_usuario(String actor, String usuario) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Dado("que {word} cierra sesión e ingresa como {string}")
    public void que_cierra_sesion_e_ingresa_como(String actor, String otroUsuario) {
        theActorCalled(actor).attemptsTo(
                CerrarSesion.ahora(),
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con(otroUsuario, CLAVE)
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiere_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                TransferirDinero.elMonto(monto, beneficiario)
        );
    }

    @Cuando("intenta transferir {double} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                TransferirDinero.elMonto(monto, beneficiario)
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                AceptarDialogoConfirmacion.ahora()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        Actor actor = theActorInTheSpotlight();
        String numero = actor.asksFor(TextoDe.el(ConfirmacionScreen.numeroOperacion));
        Assertions.assertThat(numero).isNotBlank();
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TextoDe.el(DashboardScreen.SALDO_PRINCIPAL)).isEqualTo(saldoEsperado)
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TextoDe.el(TransferenciaScreen.avisoError)).isEqualTo(mensajeEsperado)
        );
    }
}
