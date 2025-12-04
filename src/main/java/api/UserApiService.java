package api;

import kong.unirest.HttpResponse;
import kong.unirest.JsonNode;
import kong.unirest.Unirest;

public class UserApiService {

    private final String BASE_API_URL = "https://jsonplaceholder.typicode.com";

    /**
     * Execute the POST request to simulate creating a new user record.
     */

    public HttpResponse<JsonNode> createNewUser(String name, String email){
        //1. Construct the Request Body
        String requestBody = String.format("{\"name\":\"%s\",\"username\":\"apiuser\",\"email\":\"%s\"}",name,email);

        //2. Execute the POST request using Unitest
        kong.unirest.HttpResponse<JsonNode> response =
                Unirest.post(BASE_API_URL + "/users")
                        .header("accept","application/json")
                        .body(requestBody)
                        .asJson();
        //Execute the call and expects a JSON response

        return response;
    }

}
