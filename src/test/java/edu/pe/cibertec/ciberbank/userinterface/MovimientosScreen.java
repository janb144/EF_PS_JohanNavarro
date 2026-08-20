package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Pantalla de movimientos. lst_movimientos viene dado en el enunciado;
 * txt_contador_movimientos es un supuesto razonable — revisar con el
 * Appium Inspector.
 */
public class MovimientosScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private MovimientosScreen() {
    }

    public static final Target listaMovimientos =
            Target.the("lista de movimientos").located(By.id(PAQUETE + "lst_movimientos"));

    public static final Target textoContador =
            Target.the("contador de movimientos mostrados").located(By.id(PAQUETE + "txt_contador_movimientos"));
}
