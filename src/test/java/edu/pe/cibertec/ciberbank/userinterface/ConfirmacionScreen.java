package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Ventanita nativa de Android que confirma la transferencia. Los ids
 * android:id/button1 y button2 vienen dados en el enunciado.
 */
public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConfirmacionScreen() {
    }

    public static final Target botonAceptar =
            Target.the("botón aceptar del diálogo nativo").located(By.id("android:id/button1"));

    public static final Target botonCancelar =
            Target.the("botón cancelar del diálogo nativo").located(By.id("android:id/button2"));

    public static final Target numeroOperacion =
            Target.the("número de operación generado").located(By.id(PAQUETE + "txt_numero_operacion"));
}
