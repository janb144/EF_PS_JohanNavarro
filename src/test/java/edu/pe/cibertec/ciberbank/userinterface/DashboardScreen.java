package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators del dashboard. */
public class DashboardScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private DashboardScreen() {
    }

    public static final Target SALUDO =
            Target.the("saludo de bienvenida").located(By.id(PAQUETE + "lbl_bienvenida"));

    public static final Target SALDO_PRINCIPAL =
            Target.the("saldo de la cuenta principal").located(By.id(PAQUETE + "lbl_saldo_principal"));

    public static final Target CUENTA_PRINCIPAL =
            Target.the("cuenta principal").located(By.id(PAQUETE + "lbl_cuenta_principal"));

    public static final Target BOTON_MENU =
            Target.the("botón del menú lateral").located(By.id(PAQUETE + "btn_menu"));

    // --- Accesos rápidos usados por las preguntas 2 y 3 (Transferencia, Movimientos,
    // Cerrar sesión). Nombrados en camelCase a pedido; revisar con Appium Inspector
    // que btn_transferir y btn_movimientos coincidan con la app real, igual que ya
    // se hizo con btn_servicios para el módulo de servicios. btn_cerrar_sesion sí
    // viene indicado en el enunciado del caso de laboratorio. ---

    public static final Target botonTransferir =
            Target.the("botón para abrir transferencias").located(By.id(PAQUETE + "btn_transferir"));

    public static final Target botonMovimientos =
            Target.the("botón para abrir movimientos").located(By.id(PAQUETE + "btn_movimientos"));

    public static final Target botonCerrarSesion =
            Target.the("botón de cerrar sesión").located(By.id(PAQUETE + "btn_cerrar_sesion"));
}
