package com.rest.basics.rahulUdemy.api;


import com.rest.basics.rahulUdemy.ReusableFiles.ReusableMethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class basics {
    public static void main(String[] args) throws IOException {
    //validate if Add Place API is working as Expected
    // Given - all input details
    // When - Submit the API - Resource, HTTP method
    // Then - validate the response
    // External file - content of the file to STRING -------> [Content of file can convert into Byte -> Byte data to STRING ]

        //POST CALL
        System.getProperty("user.Dir");
        RestAssured.baseURI= "https://rahulshettyacademy.com";
        String response = given().log().all().queryParam("key", "qaclick123").
                header("Content-Type","application/json").
                //body(payload.AddPlace()).
                body(new String(Files.readAllBytes(Paths.get(System.getProperty("user.dir")+"/learningDocs/addPlace.json")))).

                when().post("/maps/api/place/add/json").
                then().assertThat().statusCode(200).body("scope", equalTo("APP")).
                   header("server", "Apache/2.4.52 (Ubuntu)").
                extract().response().asString();
        System.out.println(response);

        // to convert String to Json
        JsonPath js1 = new JsonPath(response);
        String placeId = js1.getString("place_id");
        System.out.println(placeId);

        //update Place - PUT CALL
        String newAddress = "Summer Walk, Africa";
        given().log().all().queryParam("key", "qaclick123").
                header("Content-Type","application/json").
                body("{\n" +
                        "\"place_id\":\""+placeId+"\",\n" +
                        "\"address\":\""+newAddress+"\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}\n").
                when().put("/maps/api/place/update/json").
                then().assertThat().log().all().
                        statusCode(200).body("msg", equalTo("Address successfully updated"));

        //GET CALL
        String getPlaceResponse = given().log().all().queryParam("key", "qaclick123").
                queryParam("place_id", placeId).
                when().get("/maps/api/place/get/json").
                then().assertThat().log().all().statusCode(200).
                extract().response().asString();
        JsonPath js2 = ReusableMethods.rawToJson(getPlaceResponse);

        String actulaAddress = js2.getString("address");
        System.out.println(actulaAddress);
        Assert.assertEquals(actulaAddress, newAddress);

    }
}
