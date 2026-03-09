package org.example.NonBDDStyle;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Lab04 {
    @Test
    public void TestNonBDDStylePOSTPositive(){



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
RequestSpecification rs = RestAssured.given();
        rs.baseUri(Base_URL);
                rs.basePath(Base_Path);
                        rs.contentType(ContentType.JSON);
                        rs.body(payload).log().all();

                  Response response = rs.post();
        System.out.println(response.asString());
        Assert.assertEquals(response.getStatusCode(),200);
                //.when().post().then().log().all().statusCode(200);

    }
}


