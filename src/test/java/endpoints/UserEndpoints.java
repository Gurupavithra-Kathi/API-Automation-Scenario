package endpoints;


import static io.restassured.RestAssured.given;

import io.restassured.response.Response;
import payload.UserPayload;
import specifications.RequestSpecBuilderUtil;

public class UserEndpoints {
    public static Response createUser(UserPayload payload) {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
                .body(payload)
                .when()
                .post("/api/users");
    }
    public static Response getUser(int userId) {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
                .when()
                .get("/api/users/" + userId);
    }
    public static Response updateUser(int id, UserPayload payload) {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
                .body(payload)
                .when()
                .put("/api/users/" + id);
    }
    public static Response deleteUser(int userId) {
        return given()
                .spec(RequestSpecBuilderUtil.getRequestSpec())
                .when()
                .delete("/api/users/" + userId);
    }
}
