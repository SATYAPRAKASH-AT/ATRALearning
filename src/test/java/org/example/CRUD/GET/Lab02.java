package org.example.CRUD.GET;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;



public class Lab02 {
    @Test
    public void TestBDDStylePOSTPositive(){

        String Base_URL ="https://restful-booker.herokuapp.com";
        String Base_Path = "/booking";
        String payload = "{\n" +
                "    \"firstname\" : \"Satya\",\n" +
                "    \"lastname\" : \"Prakash\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";
        RestAssured.given().baseUri(Base_URL).basePath(Base_Path).contentType(ContentType.JSON).body(payload).log().all()
                .when().post().then().log().all().statusCode(200);

    }
}
