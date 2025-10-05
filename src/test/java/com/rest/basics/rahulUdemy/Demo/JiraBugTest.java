package com.rest.basics.rahulUdemy.Demo;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.io.File;

public class JiraBugTest {
    @Test
    public void jiraBugCreate(){
        RestAssured.baseURI = "https://mahendranchandrasekar7.atlassian.net/";
        String createIssueResponse = given().
                    header("Content-Type","application/json").
                    header("Authorization","Basic bWFoZW5kcmFuLmNoYW5kcmFzZWthcjdAZ21haWwuY29tOkFUQVRUM3hGZkdGMHh1Q2NXcHkzcnFwOE5iUWM4clU3MTQwQ0JKNGs5SFVZeDYxQzBMRTB6UUxhanIycmlFV01JVG4yemQybGl0dDJjM0I4YkVzSW5nd3ktX0NCNzZmcEJwOFFldWJSQmdTX193X2ViczN5ck1wbXZCMmR5Sjh2VHNqUlJyeTZfYTNaemhQUEVDTG9uS0ZpVkR2V01odnoxaXFoTGMtbVE0akZJX05YS1Utczg5VT1BNDI5MzkxMw==").
                    body("{\n" +
                            "    \"fields\": {\n" +
                            "       \"project\":\n" +
                            "       {\n" +
                            "          \"key\": \"SCRUM\"\n" +
                            "       },\n" +
                            "       \"summary\": \"BootStraps not working - Automation\",\n" +
                            "       \"description\": \"Creating of an issue using project keys and issue type names using the REST API\",\n" +
                            "       \"issuetype\": {\n" +
                            "          \"name\": \"Bug\"\n" +
                            "       }\n" +
                            "   }\n" +
                            "}").log().all().
                    post("rest/api/2/issue").then().log().all().assertThat().statusCode(201).
                    extract().response().asString();

        JsonPath js = new JsonPath(createIssueResponse);
        String issueId = js.getString("id");
        System.out.println(issueId);

    // Add attachment
      given().
         /*header("Content-Type","application/json")    - Content-Type application/json is not valid when using multiparts*/
         header("X-Atlassian-Token","no-check").pathParam("key", issueId).
         header("Authorization","Basic bWFoZW5kcmFuLmNoYW5kcmFzZWthcjdAZ21haWwuY29tOkFUQVRUM3hGZkdGMHh1Q2NXcHkzcnFwOE5iUWM4clU3MTQwQ0JKNGs5SFVZeDYxQzBMRTB6UUxhanIycmlFV01JVG4yemQybGl0dDJjM0I4YkVzSW5nd3ktX0NCNzZmcEJwOFFldWJSQmdTX193X2ViczN5ck1wbXZCMmR5Sjh2VHNqUlJyeTZfYTNaemhQUEVDTG9uS0ZpVkR2V01odnoxaXFoTGMtbVE0akZJX05YS1Utczg5VT1BNDI5MzkxMw==").
         multiPart("file", new File("D:\\Mahendran\\Office\\AutomationCode\\UdemyRestAssured_Rahul\\learningDocs\\importantNotes.txt")).log().all().
      post("rest/api/2/issue/{key}/attachments").then().log().all().assertThat().statusCode(200);

    }
}
