package edu.pe.cibertec.ciberbank.runners;

/**
 * Este runner ya no hace falta: LoginRunner selecciona toda la carpeta
 * "features" (SelectClasspathResource("features")), así que ya corre
 * login, transferencia y movimientos juntos. Si se deja este archivo con
 * su propio @Suite, las pruebas de movimientos se ejecutarían dos veces.
 * Para ejecutar solo esta característica usa:
 *   mvn clean verify -Dtags="@movimientos or @perfil"
 *
 * Puedes borrar este archivo cuando quieras; se dejó vacío a propósito
 * para no duplicar la ejecución de las pruebas.
 */
public class MovimientosRunner {
}
