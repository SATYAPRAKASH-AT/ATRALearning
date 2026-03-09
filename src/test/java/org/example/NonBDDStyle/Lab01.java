package org.example.NonBDDStyle;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Lab01 {

    RequestSpecification rs = RestAssured.given();

    @Test
     public void  GetrequestNonBDDStyle(){

        rs.baseUri("https://api.zippopotam.us/");
        rs.basePath("/IN/110059");
        rs.when().get();
        rs.then().log().all().statusCode(200);
    }

    @Test
    public void  GetrequestNonBDDStyle1(){

        rs.baseUri("https://api.zippopotam.us/");
        rs.basePath("/IN/110058");
        rs.when().get();
        rs.then().log().all().statusCode(200);

}}
