package org.example.Tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Delete;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DeletePet implements Task {

    public static Performable deLaMesa() {
        return instrumented(DeletePet.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String petId = actor.recall("petId");

        actor.attemptsTo(
                Delete.from("/pet/{id}")
                        .with(requestSpecification -> requestSpecification
                                .pathParam("id", petId)
                                .contentType(ContentType.JSON)
                                .log().all())
        );

        SerenityRest.lastResponse().body().prettyPrint();
    }
}