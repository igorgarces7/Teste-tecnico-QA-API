package com.dogapi.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@DisplayName("Testes de Integração - Dog API")
public class DogApiTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://dog.ceo/api";
    }

    @Test
    @DisplayName("Deve listar todas as raças com sucesso")
    public void deveListarTodasAsRacas() {
        given()
            .contentType(ContentType.JSON)
        .when()
            .get("/breeds/list/all")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", notNullValue());
    }

    @Test
    @DisplayName("Deve retornar imagens de uma raça específica (Hound)")
    public void deveRetornarImagensDeUmaRaca() {
        given()
            .pathParam("breed", "hound")
        .when()
            .get("/breed/{breed}/images")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", hasSize(greaterThan(0)))
            .body("message[0]", containsString("https://images.dog.ceo/"));
    }

    @Test
    @DisplayName("Deve retornar uma imagem aleatória")
    public void deveRetornarImagemAleatoria() {
        when()
            .get("/breeds/image/random")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", containsString("https://images.dog.ceo/"));
    }
}