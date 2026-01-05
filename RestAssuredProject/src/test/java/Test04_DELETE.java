import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Test04_DELETE {

    @Test
    void deletePurchaseOrderById() {
        
        String baseUrl = "https://petstore.swagger.io/v2/store/order/";

        int orderId = 1;
        Response response = RestAssured.delete(baseUrl + orderId);

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
    }
}
