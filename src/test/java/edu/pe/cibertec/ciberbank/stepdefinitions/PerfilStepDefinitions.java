package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.tasks.CerrarSesion;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.PresionarBotonAtras;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Antes esta clase solo tenía System.out.println; ahora sí verifica de
 * verdad que cerrar sesión regresa al login y que el botón atrás del
 * sistema no vuelve a meter al usuario al dashboard.
 */
public class PerfilStepDefinitions {

    @Cuando("pulsa el botón de cerrar sesión")
    public void pulsa_el_boton_de_cerrar_sesion() {
        theActorInTheSpotlight().attemptsTo(
                CerrarSesion.ahora(),
                EsperarLaPantallaDeLogin.queSeMuestre()
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberia_regresar_a_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.CAMPO_USUARIO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @Y("presiona el botón atrás del sistema")
    public void presiona_el_boton_atras_del_sistema() {
        theActorInTheSpotlight().attemptsTo(
                PresionarBotonAtras.delSistema()
        );
    }

    @Entonces("debería seguir viendo la pantalla de login")
    public void deberia_seguir_viendo_la_pantalla_de_login() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.CAMPO_USUARIO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
