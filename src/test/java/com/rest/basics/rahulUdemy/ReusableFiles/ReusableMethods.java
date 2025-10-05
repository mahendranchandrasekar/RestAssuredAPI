package com.rest.basics.rahulUdemy.ReusableFiles;

import io.restassured.path.json.JsonPath;

public class ReusableMethods {
    public static JsonPath rawToJson(String response) {
        JsonPath js1 = new JsonPath(response);
        return js1;


    }
}
