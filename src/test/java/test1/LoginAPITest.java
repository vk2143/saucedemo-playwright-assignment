package test1;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAPITest {

    @Test
    public void loginAPI(){

        String body = "{\n" +
                "\"email\":\"amit.patel@gmail.com\",\n" +
                "\"password\":\"1244556\",\n" +
                "\"language\":\"en\"\n" +
                "}";

        Response response = RestAssured
                .given()
                .header("Content-Type","application/json")
                .body(body)
                .post("https://dev.api.rukkor.com/auth/login");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(),200);
    }
}
