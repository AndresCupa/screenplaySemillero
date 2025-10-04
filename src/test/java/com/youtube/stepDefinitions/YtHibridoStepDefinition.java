package com.youtube.stepDefinitions;



import com.youtube.models.Modelos2;
import com.youtube.tasks.DarLike;
import cucumber.api.java.Before;
import cucumber.api.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;


import java.io.IOException;
import java.util.List;

public class YtHibridoStepDefinition {
    @Before
    public void before()throws IOException {
        OnStage.setTheStage(new OnlineCast());
    }
    @When("^doy click a un video$")
    public void doyClickAUnVideoSusosShow(List<Modelos2> inyection) {
        OnStage.theActorInTheSpotlight().attemptsTo(DarLike.on(inyection.get(0).getLogin(),inyection.get(0).getPassword()));
    }
    @Then("^quiero darle like$")
    public void quieroDarleLikeSusosShow() {

    }

}
