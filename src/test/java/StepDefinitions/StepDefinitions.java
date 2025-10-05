package StepDefinitions;

import static org.junit.Assert.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResourcesEnum;
import resources.TestDataBuild;
import resources.Utils;

import java.io.IOException;

import static io.restassured.RestAssured.given;

public class StepDefinitions extends Utils {
    RequestSpecification requestSpec;
    ResponseSpecification responseSpec;
    Response response;
    TestDataBuild data = new TestDataBuild();
  //static keyword used - place_id variable will be shared across the Testcases for that Particular RUN
    static String place_id;

    @Given("Add Place payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String language, String address) throws IOException {

        requestSpec = given().spec(requestSpecification()).body(data.addPlacePayload(name, language, address));
    }


    @When("user calls {string} with {string} http request")
    public void user_calls_with_post_http_request(String resource, String method) {

        APIResourcesEnum resourceAPI= APIResourcesEnum.valueOf(resource);
        System.out.println(resourceAPI.getResource());

        responseSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
        if(method.equalsIgnoreCase("POST"))
            response = requestSpec.when().post(resourceAPI.getResource());
        else if(method.equalsIgnoreCase("GET"))
            response = requestSpec.when().get(resourceAPI.getResource());
        else if(method.equalsIgnoreCase("DELETE"))
            response = requestSpec.when().delete(resourceAPI.getResource());
    }
    @Then("the API call got success with status code {int}")
    public void the_api_call_got_success_with_status_code(Integer int1) {
        assertEquals(response.getStatusCode(),200);
    }

    @Then("{string} in response body is {string}")
    public void in_response_body_is_ok(String keyValue, String Expectedvalue) {

        assertEquals(getJsonPath(response,keyValue), Expectedvalue);

    }

    @Then("verify place_Id created maps to {string} using {string}")
    public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
        // get API call
        place_id = getJsonPath(response,"place_id");
        requestSpec = given().spec(requestSpecification()).queryParam("place_id", place_id);
        user_calls_with_post_http_request(resource, "GET");

        String actualName = getJsonPath(response, "name");
        assertEquals(actualName, expectedName);
    }

    @Given("DeletePlace Payload")
    public void delete_place_payload() throws IOException {

        requestSpec = given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
    }

}
