package com.rest.basics.rahulUdemy.ReusableFiles;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GraphQLScript {
    @Test
    //GraphQL - Query method
    public void QueryMethod() {
        int characterId = 8;
        int episodeId = 15958;
        int locationId = 23351;
        String response = given().log().all().header("Content-Type","application/json").
        body("{\"query\":\"query($characterId : Int!, $episodeId :Int!, $locationId :Int!) {\\n  character(characterId: $characterId) {\\n    name\\n    gender\\n    status\\n    id\\n  }\\n  location(locationId: $locationId) {\\n    name\\n    dimension\\n  }\\n  episode(episodeId: $episodeId) {\\n    name\\n    air_date\\n    episode\\n  }\\n  characters(filters: {name: \\\"Rahul\\\"}) {\\n    info {\\n      count\\n    }\\n    result {\\n      name\\n      type\\n    }\\n  }\\n  episodes(filters: {episode: \\\"HIT 3\\\"}) {\\n    result {\\n      id\\n      name\\n      air_date\\n      episode\\n    }\\n  }\\n}\\n\",\"variables\":{\"characterId\":"+characterId+",\"episodeId\":"+episodeId+",\"locationId\":"+locationId+"}}").
        when().post("https://rahulshettyacademy.com/gq/graphql").
        then().extract().response().asString();

        System.out.println(response);
        JsonPath js = new JsonPath(response);
        String episodeName = js.getString("data.episode.name");
        Assert.assertEquals(episodeName, "Cricket");
    }

    @Test
    //GraphQL - Mutation method
    public void MutationMethod() {
        String characterName = "Kane Willamson";
        String locationName = "NewZealand";
        String episodeName = "Squid Game";
        String response = given().log().all().header("Content-Type","application/json").
                body("{\"query\":\"mutation ($locationName:String!, $characterName:String!, $episodeName:String!) {\\n  createLocation(location :{name: $locationName, type: \\\"Southzone\\\", dimension: \\\"234\\\"})\\n{\\n  id\\n}\\n  createCharacter(character: {name: $characterName, type:\\\"IT Professional\\\", status:\\\"Alive\\\", species: \\\"HumanBeing\\\", gender:\\\"male\\\", image:\\\"png\\\", originId: 15, locationId: 15})\\n  {\\n    id\\n  }\\n  \\ncreateEpisode(episode:{name: $episodeName, air_date: \\\"09-08-2025\\\", episode: \\\"Four\\\"})\\n  {\\n    id\\n  }\\n  deleteLocations(locationIds:[23345, 23344])\\n  {\\n    locationsDeleted\\n  }\\n}\",\"variables\":{\"locationName\":\""+locationName+"\",\"characterName\":\""+characterName+"\",\"episodeName\":\""+episodeName+"\"}}").
                when().post("https://rahulshettyacademy.com/gq/graphql").
                then().extract().response().asString();

        System.out.println(response);
        JsonPath js = new JsonPath(response);

    }


}
