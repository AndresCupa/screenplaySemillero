package com.youtube.tasks;

import com.youtube.userInterface.GoogleLoginUI;
import com.youtube.userInterface.YtHomeUI;
import com.youtube.userInterface.YtListaVideosUI;
import com.youtube.userInterface.YtPlaylistUI;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;

public class AddPlaylist implements Task {

    private String  login, password, busqueda;
    public AddPlaylist(String login, String password, String busqueda) {
        this.login = login;
        this.password = password;
        this.busqueda = busqueda;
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
                Enter.theValue(busqueda).into(YtHomeUI.TXT_BARRA_BUSCAR),
                Click.on(YtHomeUI.BTN_BUSCAR),
                Click.on(YtListaVideosUI.BTN_PLAYLIST_COMPLETA),
                Click.on(YtPlaylistUI.BTN_GUARDAR_PLAYLIST)
        );
    }
    public static Performable on(String login, String password,String busqueda){
        return Instrumented.instanceOf(AddPlaylist.class).withProperties(login,password,busqueda);
    }
}
