package edu.pe.cibertec.ciberbank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

/**
 * Hace scroll hacia abajo en la lista de movimientos con un gesto W3C
 * (el estándar que exige Appium 2), como lo haría una persona con el dedo.
 * Se repite un par de veces para asegurar que se dispare la carga
 * progresiva hasta el final de la lista.
 */
public class DesplazarLista implements Task {

    public static DesplazarLista hastaElFinal() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }

        WebElement lista = driver.findElement(
                By.id("edu.pe.cibertec.ciberbank:id/lst_movimientos"));

        // Cada swipe carga una tanda nueva de 15 movimientos; con 2 barridos
        // alcanza para llegar al final de la lista de este escenario.
        for (int vez = 0; vez < 2; vez++) {
            deslizarHaciaArriba((Interactive) driver, lista);
        }
    }

    private void deslizarHaciaArriba(Interactive driver, WebElement lista) {
        Dimension tamano = lista.getSize();
        int puntoX = tamano.getWidth() / 2;
        int puntoYInicio = (int) (tamano.getHeight() * 0.80);
        int puntoYFin = (int) (tamano.getHeight() * 0.20);

        PointerInput dedo = new PointerInput(PointerInput.Kind.TOUCH, "dedo");
        Sequence swipe = new Sequence(dedo, 0);
        swipe.addAction(dedo.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), puntoX, puntoYInicio));
        swipe.addAction(dedo.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(dedo, Duration.ofMillis(200)));
        swipe.addAction(dedo.createPointerMove(Duration.ofMillis(400),
                PointerInput.Origin.viewport(), puntoX, puntoYFin));
        swipe.addAction(dedo.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
}
