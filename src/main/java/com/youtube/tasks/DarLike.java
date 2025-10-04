package com.youtube.tasks;

import com.youtube.interactions.ClickRandomHome;
import com.youtube.userInterface.GoogleLoginUI;
import com.youtube.userInterface.YtHomeUI;
import com.youtube.userInterface.YtVideoUI;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;

public class DarLike implements Task {
    private String  login, password;
    public DarLike(String login, String password) {
        this.login = login;
        this.password = password;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(YtHomeUI.BTN_ACCEDER),
                Enter.theValue(login).into(GoogleLoginUI.TXT_BARRA_CORREO),
                Enter.keyValues(Keys.ENTER).into(GoogleLoginUI.TXT_BARRA_CORREO)
        );
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        actor.attemptsTo(
                Enter.theValue(password).into(GoogleLoginUI.TXT_BARRA_PASSWORD),
                Enter.keyValues(Keys.ENTER).into(GoogleLoginUI.TXT_BARRA_PASSWORD)
        );
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        actor.attemptsTo(
                ClickRandomHome.on()
        );
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        actor.attemptsTo(
                Click.on(YtVideoUI.BTN_LIKE)
        );
    }
    public static Performable on(String login, String password){
        return Instrumented.instanceOf(DarLike.class).withProperties(login,password);
    }
}
