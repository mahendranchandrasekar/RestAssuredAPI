package com.rest.basics.rahulUdemy.ReusableFiles;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DynamicJson {
    @Test(dataProvider = "BooksData")
    public void addBook(String isbn, String aisle) {
        RestAssured.baseURI = "http://216.10.245.166";
        String response = given().header("Content-Type","application/json").
        body(payload.Addbook(isbn,aisle)).
        when().post("/Library/Addbook.php").
        then().log().all().assertThat().statusCode(200).
                extract().response().asString();
        JsonPath js = ReusableMethods.rawToJson(response);
        String id = js.get("ID");
        System.out.println(id);
    //deleteBook
    }

    @DataProvider(name="BooksData")
    public Object[][] getData() {
        //Array=Collection of Elements
        //multiDimensional array = collection of Arrays
        return new Object[][] {{"Java","12345"}, {"Python","96325"}, {"Ruby","96857"} };
    }
}
