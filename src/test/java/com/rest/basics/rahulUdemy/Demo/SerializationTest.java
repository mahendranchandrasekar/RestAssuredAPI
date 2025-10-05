package com.rest.basics.rahulUdemy.Demo;

import com.rest.basics.rahulUdemy.Pojo.AddPlace;
import com.rest.basics.rahulUdemy.Pojo.Location;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class SerializationTest {
    @Test
    public void serializedMethod() {
        RestAssured.baseURI= "https://rahulshettyacademy.com";
        AddPlace addPlace = new AddPlace();
        addPlace.setAccuracy(50);
        addPlace.setAddress("29, side layout, cohen 09");
        addPlace.setLanguage("French-IN");
        addPlace.setPhone_number("(+91) 983 893 3996");
        addPlace.setWebsite("https://rahulshettyacademy.com");
        addPlace.setName("Frontline house");

        List<String> myList = new ArrayList<String>();
        myList.add("shoe park");
        myList.add("shop");
        addPlace.setTypes(myList);

        Location loc = new Location();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);
        addPlace.setLocation(loc);

        Response res = given().queryParam("key", "qaclick123").
                body(addPlace).
                when().post("/maps/api/place/add/json").
                then().assertThat().statusCode(200).extract().response();

        String responseString = res.asString();
        System.out.println(responseString);
    }
}
