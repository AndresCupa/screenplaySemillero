package com.youtube.stepDefinitions;
import com.youtube.driver.SeleniumWebDriver;
import com.youtube.globalVar.Global;
import com.youtube.tasks.FlujoAleatorio;
import com.youtube.userInterface.YtVideoUI;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;

import java.io.IOException;

public class YtRandomClickStepDefinition {
    //Before cucumber: define las variables de usuario e instancia el actor
    @Before
    public void before()throws IOException {
        OnStage.setTheStage(new OnlineCast());
    }
    @Given("^que estoy en la pagina principal de (.*)$")
    public void queEstoyEnLaPaginaPrincipalDe(String arg1) {
        OnStage.theActorCalled("Nombre").can(BrowseTheWeb.with(SeleniumWebDriver.ChromeWebDriver().on(arg1)));
    }
    @When("^quiero escuchar una (.*)$")
    public void quieroEscucharUnaLlamadoDeEmergencia(String modelo) {
        OnStage.theActorInTheSpotlight().attemptsTo(FlujoAleatorio.on(modelo));
    }
    @Then("^tomo la cancion (.*) y la escucho$")
    public void laAgregoAMiListaDeReproduccion(String modelo) {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(WebElementQuestion.the(YtVideoUI.LBL_VID1.of(modelo)), WebElementStateMatchers.containsText(Global.randomModel)));
    }
}
