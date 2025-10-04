package com.youtube.tasks;

import com.youtube.interactions.ClickRandom;
import com.youtube.userInterface.YtHomeUI;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class FlujoAleatorio implements Task {

    private String cancion;

    public FlujoAleatorio(String cancion){
        this.cancion = cancion;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(cancion).into(YtHomeUI.TXT_BARRA_BUSCAR),
                Click.on(YtHomeUI.BTN_BUSCAR),
                ClickRandom.on()
        );
    }
    public static Performable on(String cancion){
        return Instrumented.instanceOf(FlujoAleatorio.class).withProperties(cancion);
    }
}
