package com.youtube.stepDefinitions;

import com.youtube.tasks.SuscribirseFallido;
import cucumber.api.java.Before;
import cucumber.api.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.io.IOException;

public class FailStepDefinitions {
    @Before
    public void before()throws IOException {
        OnStage.setTheStage(new OnlineCast());
    }
    @When("^quiero suscribirme a un canal$")
    public void quieroSuscribirmeAUnCanal() {
        OnStage.theActorInTheSpotlight().attemptsTo(SuscribirseFallido.on());
    }
    @Then("^me pide logearme con una cuenta de google$")
    public void mePideLogearmeConUnaCuentaDeGoogle() {

    }

}
