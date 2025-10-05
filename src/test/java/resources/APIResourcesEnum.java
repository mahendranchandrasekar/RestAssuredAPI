package resources;
//Enum -- is a Special class in Java which has collection of CONSTANTS or METHODS
public enum APIResourcesEnum {

    AddPlaceAPI("/maps/api/place/add/json"),
    getPlaceAPI("/maps/api/place/get/json"),
    deletePlaceAPI("/maps/api/place/delete/json");

    private String resource;

    APIResourcesEnum(String resource) {
        this.resource=resource;
    }

    public String getResource(){
        return resource;
    }
}
