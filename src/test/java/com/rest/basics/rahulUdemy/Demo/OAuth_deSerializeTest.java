package com.rest.basics.rahulUdemy.Demo;

import com.rest.basics.rahulUdemy.Pojo.Api;
import com.rest.basics.rahulUdemy.Pojo.WebAutomation;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.rest.basics.rahulUdemy.Pojo.GetCourse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class    OAuth_deSerializeTest {
    @Test
    public void oAuth() {
        String[] courseTitles = {"Selenium Webdriver Java","Cypress","Protractor"};

        String oAuthResponse = given().
                formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com").
                formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W").
                formParams("grant_type", "client_credentials").
                formParams("scope", "trust").
                when().log().all().
                post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
        System.out.println(oAuthResponse);
        
        JsonPath jsonPath = new JsonPath(oAuthResponse);
        String accessToken = jsonPath.getString("access_token");

        //De-Serialization --> Convert Payload Response into Java Object
        GetCourse gc = given().
                   queryParams("access_token", accessToken).
                   when().log().all().
                   get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
        System.out.println(gc.getLinkedIn());
        System.out.println(gc.getInstructor());

        List<Api> apiCourses =  gc.getCourses().getApi();
        for(int i =0; i<apiCourses.size(); i++){
            if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")){
                {
                    System.out.println(apiCourses.get(i).getPrice());
                }
            }
        }

        ArrayList<String> al = new ArrayList<String>();
        List<WebAutomation> webCourses = gc.getCourses().getWebAutomation();
        for(int j=0; j<webCourses.size(); j++){
            al.add(webCourses.get(j).getCourseTitle());
        //Arrays.asList - this method used to convert Arrays into ArrayList
        List<String> expectedList = Arrays.asList(courseTitles);
        //Assert.assertTrue(al.equals(expectedList));

        }



    }


}
