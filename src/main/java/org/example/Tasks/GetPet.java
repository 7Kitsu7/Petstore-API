package org.example.Tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetPet implements Task {
    private final String customId;

    public GetPet(String customId) {
        this.customId = customId;
    }

    public static Performable conId(String customId) {
        return instrumented(GetPet.class, customId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String petId = (customId != null) ? customId : actor.recall("petId");

        actor.attemptsTo(
                Get.resource("/pet/{id}")
                        .with(requestSpecification -> requestSpecification
                                .pathParam("id", petId)
                                .contentType(ContentType.JSON)
                                .log().all())
        );

        SerenityRest.lastResponse().body().prettyPrint();
    }
}