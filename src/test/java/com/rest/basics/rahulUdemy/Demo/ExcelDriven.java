package com.rest.basics.rahulUdemy.Demo;

import com.rest.basics.rahulUdemy.ReusableFiles.ReusableMethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;
import resources.DataDriven;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class ExcelDriven {

    @Test
    public void postDataXML() throws IOException {
        DataDriven dataDriven = new DataDriven();
        ArrayList data = dataDriven.getData("RestAddbook","RestAssured");

        HashMap<String, Object> map1 = new HashMap<>();
        map1.put("name", data.get(1));
        map1.put("isbn", data.get(2));
        map1.put("aisle", data.get(3));
        map1.put("author", data.get(4));

        /*HashMap<String, Object> map2 = new HashMap<>();
        map2.put("lat", "12");
        map2.put("lng", "34");
        map2.put("location", map1);*/


        RestAssured.baseURI="http://216.10.245.166";
        String resp= given().
                            header("Content-Type","application/json").
                            body(map1).
                           when().log().all().
                           post("/Library/Addbook.php").
                           then().assertThat().statusCode(200).
                           extract().response().asString();
        JsonPath js = ReusableMethods.rawToJson(resp);
        String id = js.get("ID");
        System.out.println(id);
    }
}
