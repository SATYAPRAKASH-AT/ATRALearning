package org.example.Schemavalid.gson.JsonSchemaValidation;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

import java.io.File;

public class Lab01 {

    @Test
    public void JSValidation(){
        RestAssured.given()
                .baseUri("https://jsonplaceholder.typicode.com/posts/2")
                .when().get().then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(new File("src/test/java/org/example/Schemavalid/gson/JsonSchemaValidation/schema.json")));
    }
}