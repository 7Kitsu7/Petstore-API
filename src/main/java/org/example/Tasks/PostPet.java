package org.example.Tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostPet implements Task {
    private final String id;
    private final String nombre;
    private final String photoUrl;
    private final String estado;

    public PostPet(String id, String nombre, String photoUrl, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.photoUrl = photoUrl;
        this.estado = estado;
    }

    public static Performable conDatos(String id, String nombre, String photoUrl, String estado) {
        return instrumented(PostPet.class, id, nombre, photoUrl, estado);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember("petId", id);
        actor.remember("petName", nombre);
        actor.remember("petPhotoUrl", photoUrl);

        actor.attemptsTo(
                Post.to("/pet")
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
                                        }""".formatted(id, nombre, photoUrl, estado)
                                ).log().all())
        );

        SerenityRest.lastResponse().body().prettyPrint();
    }
}