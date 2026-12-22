package com.accountx.qa.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * CAPA QUESTION (Screenplay).
 * Lee el cuerpo completo de la ultima respuesta, tal como llego. Lo usa la
 * validacion de contrato, que revisa todos los campos de una vez.
 */
public class ElCuerpoDeRespuesta implements Question<String> {

    public static ElCuerpoDeRespuesta delUltimoResponse() {
        return new ElCuerpoDeRespuesta();
    }

    @Override
    public String answeredBy(Actor actor) {
        return SerenityRest.lastResponse().asString();
    }
}
