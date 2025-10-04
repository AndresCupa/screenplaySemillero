package com.youtube.tasks;

import com.youtube.interactions.ClickRandomHome;
import com.youtube.userInterface.YtVideoUI;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class SuscribirseFallido implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClickRandomHome.on(),
                Click.on(YtVideoUI.BTN_SUBSCRIBE)
        );
    }
    public static Performable on(){
        return Instrumented.instanceOf(SuscribirseFallido.class).withProperties();
    }
}
