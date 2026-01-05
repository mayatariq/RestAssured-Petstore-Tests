import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Test03_PUT {

	@Test
    void updateUser() {
        
        String baseUrl = "https://petstore.swagger.io/v2/user/";
        
     
        String usernameToUpdate = "maya123"; 
        
        
        JSONObject updatedUser = new JSONObject();
        updatedUser.put("id", 1);
        updatedUser.put("username", "maya123"); 
        updatedUser.put("firstName", "Mayaaaaa");
        updatedUser.put("lastName", "Tariqqqqq");
        updatedUser.put("email", "mayaaaa@example.com");
        updatedUser.put("password", "newpassword123");
        updatedUser.put("phone", "01122334455");
        updatedUser.put("userStatus", 1);
        
        
        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(updatedUser.toJSONString())
                .put(baseUrl + usernameToUpdate);

        // Print results
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
 }
}
