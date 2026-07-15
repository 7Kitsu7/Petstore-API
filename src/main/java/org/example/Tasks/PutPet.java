package org.example.Tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PutPet implements Task {
    private final String nuevoEstado;

    public PutPet(String nuevoEstado) {
        this.nuevoEstado = nuevoEstado;
    }

    public static Performable cambiarEstadoA(String nuevoEstado) {
        return instrumented(PutPet.class, nuevoEstado);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String petId = actor.recall("petId");
        String petName = actor.recall("petName");
        String petPhotoUrl = actor.recall("petPhotoUrl");

        actor.attemptsTo(
                Put.to("/pet")
                        .with(requestSpecification -> requestSpecification
                                .contentType(ContentType.JSON)
                                .body("""
                                        {
                                          "id": %s,
                                          "name": "%s",
                                          "photoUrls": [
                                            "%s"
                                          ],
                                          "status": "%s"
                                        }""".formatted(petId, petName, petPhotoUrl, nuevoEstado)
                                ).log().all())
        );

        SerenityRest.lastResponse().body().prettyPrint();
    }
}