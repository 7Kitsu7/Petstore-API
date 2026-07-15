package org.example.StepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.example.Questions.ResponseCode;
import org.example.Tasks.*;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

public class PetstoreStepDefinition {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el {actor} establece el endpoint de PetStore")
    public void elActorEstableceElEndpointDePetStore(Actor actor) {
        actor.whoCan(CallAnApi.at("https://petstore.swagger.io/v2"));
    }

    @Given("que el {actor} ha registrado una mascota con el {string} {string} {string} {string}")
    public void queElActorHaRegistradoUnaMascotaConEl(Actor actor, String id, String nombre, String photoUrl, String estado) {
        actor.attemptsTo(PostPet.conDatos(id, nombre, photoUrl, estado));
    }

    @When("el {actor} crea una mascota nueva con el {string} {string} {string} {string}")
    public void elActorCreaUnaMascotaNuevaConEl(Actor actor, String id, String nombre, String photoUrl, String estado) {
        actor.attemptsTo(PostPet.conDatos(id, nombre, photoUrl, estado));
    }

    @When("el {actor} realiza una solicitud GET para la mascota creada")
    public void elActorRealizaUnaSolicitudGETParaLaMascotaCreada(Actor actor) {
        actor.attemptsTo(GetPet.conId(null));
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int responseCode) {
        theActorInTheSpotlight().should(
                seeThat("El código de respuesta de la API", ResponseCode.getStatus(), equalTo(responseCode))
        );
    }

    @When("el {actor} actualiza la mascota con los datos {string} {string} {string}")
    public void elActorActualizaLaMascotaConLosDatos(Actor actor, String nombre, String photoUrl, String estado) {
        actor.remember("petName", nombre);
        actor.remember("petPhotoUrl", photoUrl);
        actor.attemptsTo(PutPet.cambiarEstadoA(estado));
    }

    @When("el {actor} elimina la mascota creada anteriormente")
    public void elActorEliminaLaMascotaCreadaAnteriormente(Actor actor) {
        actor.attemptsTo(DeletePet.deLaMesa());
    }

    @When("el {actor} consulta una mascota con ID {string} que no existe")
    public void elActorConsultaUnaMascotaConIDQueNoExiste(Actor actor, String idInexistente) {
        actor.attemptsTo(GetPet.conId(idInexistente));
    }
}