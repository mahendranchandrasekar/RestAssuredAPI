package com.rest.basics.rahulUdemy.Demo;

import com.rest.basics.rahulUdemy.Pojo.AddPlace;
import com.rest.basics.rahulUdemy.Pojo.Location;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class SpecBuilderTest {
    @Test
    public void specBuilderMethod() {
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

        RequestSpecification reqSpec1 =  new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key","qaclick123").
                setContentType(ContentType.JSON).build();

        ResponseSpecification resSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

        RequestSpecification reqSpec2 = given().spec(reqSpec1).
                body(addPlace);

        Response response = reqSpec2.when().post("/maps/api/place/add/json").
                then().spec(resSpec).extract().response();

        String responseString = response.asString();
        System.out.println(responseString);
    }
}
