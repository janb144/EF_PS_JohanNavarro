package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Pantalla para armar una transferencia. spn_beneficiario sí viene dado en el
 * enunciado; inp_monto, btn_transferir y err_transferencia son un supuesto
 * razonable (mismo patrón que la pantalla de servicios) — revisar con el
 * Appium Inspector antes de correr las pruebas contra la app real.
 */
public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target spinnerBeneficiario =
            Target.the("lista desplegable de beneficiarios").located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target campoMonto =
            Target.the("campo del monto a transferir").located(By.id(PAQUETE + "inp_monto"));

    public static final Target botonTransferir =
            Target.the("botón de transferir").located(By.id(PAQUETE + "btn_transferir"));

    public static final Target avisoError =
            Target.the("aviso de error de la transferencia").located(By.id(PAQUETE + "err_transferencia"));

    /**
     * El Spinner de Android muestra sus opciones como una lista emergente de
     * TextView. Igual que con opcionDelDesplegable en ServiciosScreen, se
     * busca la opción por el texto visible del beneficiario.
     */
    public static Target opcionBeneficiario(String nombreBeneficiario) {
        return Target.the("beneficiario: " + nombreBeneficiario)
                .located(By.xpath("//android.widget.TextView[@text='" + nombreBeneficiario + "']"));
    }
}
