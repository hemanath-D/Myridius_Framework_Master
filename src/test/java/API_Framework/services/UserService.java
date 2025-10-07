package API_Framework.services;

import io.restassured.response.Response;
import org.json.JSONObject;
import static io.restassured.RestAssured.given;

public class UserService {


    public Response registerUser(JSONObject payload) {
        return given().header("Content-Type", "application/json").body(payload.toString()).post();
    }
}


