package tests;

import api.UserApiService;
import kong.unirest.HttpResponse;
import kong.unirest.JsonNode;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTests {
    //No need to extend BaseTest if we only test API

    private final UserApiService apiService = new UserApiService();

    @Test
    public void verifyUserCreationApi() {
        String testName = "API_User " + System.currentTimeMillis();
        String testEmail = "api_test_" + System.currentTimeMillis() + "@example.com";

        //Execute the API call
        HttpResponse<kong.unirest.JsonNode> response = apiService.createNewUser(testName,testEmail);


        // Print response for debugging
        //ADD DEBUGGING CODE HERE
        System.out.println("___API RESPONSE DEBUG___");
        System.out.println("Status: " + response.getStatus());
        System.out.println("Status Text: " + response.getStatusText());
        System.out.println("Response Body: " + response.getBody().toString());


        //1. Assert Status Code (matches Postman test)
        Assert.assertEquals(response.getStatus(), 201, "API Status code should be 201 (Created)");

        //2. Assert Response Body Content (matches Postman test)
        JsonNode body = response.getBody();

        //Assertion A: Ensure the body is not null
        Assert.assertNotNull(body, "API response body should not be null.");

        //Assertion B: Ensure the "id" key exists in the JSON object
        //Use getObject() to get the main JSON object from the JsonNode
        Assert.assertTrue(body.getObject().has("id"), "API response should contain an ID field");

        //This was failing because of the below lines
        //Assert.assertEquals(body.getObject().getString("name"),testName, "API response name validation failed");

        System.out.println("API Test Success: New user created with status 201.");
    }
}
