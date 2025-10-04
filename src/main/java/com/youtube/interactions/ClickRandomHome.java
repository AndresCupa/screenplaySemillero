package com.youtube.interactions;

import com.youtube.globalVar.Global;
import com.youtube.userInterface.YtHomeUI;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Performable;

import java.util.List;
import java.util.Random;

public class ClickRandomHome implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(5000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        Random random = new Random();
        List<WebElementFacade> listaBtnVideos = YtHomeUI.BTN_VIDEO_RANDOM.resolveAllFor(actor);
        List<WebElementFacade> listaLblVideos = YtHomeUI.BTN_VIDEO_RANDOM.resolveAllFor(actor);
        int randomNumber = random.nextInt(listaBtnVideos.size() + 1);
        Global.randomModel = listaLblVideos.get(randomNumber).getText();
        listaBtnVideos.get(randomNumber).click();
        try {
            Thread.sleep(5000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
    public static Performable on(){
        return Instrumented.instanceOf(ClickRandomHome.class).withProperties();
    }
}
