package org.example.CRUD.GET;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class Lab01 {
    //BDD Style >> given , when and then
    // Non BDD style >> class and objet

    //BDD style


        @Test
        public void GetrequestBDDstyle(){
            RestAssured
                    .given()
                    .baseUri("https://api.zippopotam.us/")
                    .basePath("/IN/110059")
                    .when().log().all().get()
                    .then().log().all()
                    .statusCode(200);



        }
    }

