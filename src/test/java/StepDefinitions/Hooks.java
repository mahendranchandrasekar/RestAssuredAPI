package StepDefinitions;

import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {
    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
     //Execute this code only when place_Id is null
     //Write a code that will give you place_Id

        StepDefinitions stepdef = new StepDefinitions();
        if(StepDefinitions.place_id==null) {

            stepdef.add_place_payload_with("mahendran", "Tamil", "Radiance Suprema");
            stepdef.user_calls_with_post_http_request("AddPlaceAPI", "POST");
            stepdef.verify_place_id_created_maps_to_using("mahendran", "getPlaceAPI");
        }
    }

}
