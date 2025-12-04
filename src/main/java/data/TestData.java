package data;
//The Reader Class
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class TestData {

    private final ObjectMapper mapper = new ObjectMapper();
    private final JsonNode rootNode;

    public TestData() {
        //Load the JSON file from the resources folder
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("data/userData.json"))
        {
            if (is == null){
                throw new IOException("Resource file 'data/userData.json' not found.");
            }
            //Read the entire JSON file into a tree structure
            this.rootNode = mapper.readTree(is);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load test data: " + e.getMessage());
        }
    }

    /**
     * Read the list of test users from the JSON file.
     * @return A list of TestUser objects.
     */
    public List<TestUser> getUsers(){
        List<TestUser> users = new ArrayList<>();
        JsonNode usersNode = rootNode.path("testUsers");
        if (usersNode.isArray()){
            for (JsonNode node : usersNode){
                try {
                    //Convert JSON node to the TestUser POJO
                    users.add(mapper.treeToValue(node, TestUser.class));
                }catch (IOException e){
                    System.err.println("Error mapping user data: " + e.getMessage());
                }
            }
        }
        return users;
    }

    public List<TestProduct> getOrderData(){
        List<TestProduct> order = new ArrayList<>();
        JsonNode orderNode = rootNode.path("placeOrder");
        if (orderNode.isArray()){
            for (JsonNode node : orderNode){
                try {
                    //Convert JSON node to the TestUser POJO
                    order.add(mapper.treeToValue(node, TestProduct.class));
                }catch (IOException e){
                    System.err.println("Error mapping user data: " + e.getMessage());
                }
            }
        }
        return order;
    }


    /**
     * Reads a specific property from the 'product' section.
     * @param key The key of the product property (e.g., "searchQuery").
     * @return The property value as a String.
     */
    public String getProductProperty(String key) {
        return rootNode.path("product").path(key).asText();
    }
    //public String getOrderData(String key) {return rootNode.path("placeOrder").path(key).asText();}

}
