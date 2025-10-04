package com.youtube.stepDefinitions;

import com.youtube.models.Modelos;
import com.youtube.tasks.AddPlaylist;
import cucumber.api.java.Before;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.io.IOException;
import java.util.List;

public class YtBackgroundStepDefinition {
    @Before
    public void before()throws IOException {
        OnStage.setTheStage(new OnlineCast());
    }

    @When("^voy a crear una lista de reproduccion$")
    public void voyACrearUnaListaDeReproduccion(List<Modelos> inyection) {
        OnStage.theActorInTheSpotlight().attemptsTo(AddPlaylist.on(inyection.get(0).getUser(),inyection.get(0).getContra(),inyection.get(0).getBusqueda()));
    }

    @Then("^agrego algunas canciones a ella$")
    public void agregoAlgunasCancionesAElla() {

    }

}
