package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.AbrirMovimientos;
import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

/** Pasos de la pantalla de movimientos: abrir, scrollear y ver el contador. */
public class MovimientosStepDefinitions {

    @Cuando("abre la pantalla de movimientos")
    public void abre_la_pantalla_de_movimientos() {
        theActorInTheSpotlight().attemptsTo(
                AbrirMovimientos.desdeElDashboard()
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberia_ver_el_contador(String contadorEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(TextoDe.el(MovimientosScreen.textoContador)).isEqualTo(contadorEsperado)
        );
    }

    @Cuando("desplaza la lista hasta el final")
    public void desplaza_la_lista_hasta_el_final() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.hastaElFinal()
        );
    }
}
