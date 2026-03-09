package org.example.NonBDDStyle;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.Validatable;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Lab05 {
    RequestSpecification r = RestAssured.given();
    Response response;
    ValidatableResponse vr;
    String Token = "e878436540f965e";
    String bookingid= "1966";

    String BASE_URL = "https://restful-booker.herokuapp.com";
    String BASE_PATH = "/booking";

    @Test
    public void testputrequestNonBDD(){
    String BASE_PATH_UPDATED = BASE_PATH+"/"+ bookingid ;
    String payload = "{\n" +
            "    \"firstname\" : \"Jame\",\n" +
            "    \"lastname\" : \"Brownnn\",\n" +
            "    \"totalprice\" : 500,\n" +
            "    \"depositpaid\" : true,\n" +
            "    \"bookingdates\" : {\n" +
            "        \"checkin\" : \"2026-01-01\",\n" +
            "        \"checkout\" : \"2026-01-01\"\n" +
            "    },\n" +
            "    \"additionalneeds\" : \"Breakfast\"\n" +
            "}";
    r.baseUri(BASE_URL);
                r.basePath(BASE_PATH_UPDATED);
                r.contentType(ContentType.JSON);
                r.cookie("token", Token);
                r.body(payload).log().all();


        response = r.put();
        System.out.println(response.asString());
        Assert.assertEquals(response.getStatusCode(),200);
        //.when().post().then().log().all().statusCode(200);



    }
}
