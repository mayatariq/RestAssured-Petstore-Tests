import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Test02_POST{

    @Test
    void TestPost() {

        String url = "https://petstore.swagger.io/v2/user/createWithList";

        JSONArray usersArray = new JSONArray();

        
        JSONObject user1 = new JSONObject();
        user1.put("id", 1);
        user1.put("username", "maya123");
        user1.put("firstName", "Maya");
        user1.put("lastName", "Tariq");
        user1.put("email", "maya@example.com");
        user1.put("password", "password123");
        user1.put("phone", "0123456789");
        user1.put("userStatus", 1);

        usersArray.add(user1);

        
        JSONObject user2 = new JSONObject();
        user2.put("id", 2);
        user2.put("username", "Ahmed456");
        user2.put("firstName", "Ahmed");
        user2.put("lastName", "Mohamed");
        user2.put("email", "Ahmed@example.com");
        user2.put("password", "password456");
        user2.put("phone", "01182247946");
        user2.put("userStatus", 1);

        usersArray.add(user2);

        System.out.println(usersArray.toJSONString());

        Response response =
                RestAssured
                        .given()
                        .contentType(ContentType.JSON)
                        .body(usersArray.toJSONString())
                        .post(url);

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
    }
}
