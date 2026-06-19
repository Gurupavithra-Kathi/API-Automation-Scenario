package tests;

import assertions.AssertionUtils;
import base.BaseClass;
import endpoints.UserEndpoints;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import payload.UserPayload;

public class UserCRUDTest extends BaseClass{

    @Test
    public void createUserTest() {
    	UserPayload user=new UserPayload("Guru","QA Engineer");
        Response response=UserEndpoints.createUser(user);
        AssertionUtils.verifyStatusCode(
                response,
                201);
        AssertionUtils.verifyField(
                response,
                "name",
                "Guru");
    }
    @Test
    public void getUserTest() {
Response response=UserEndpoints.getUser(2);
AssertionUtils.verifyStatusCode(response,200);
    }
    @Test
    public void updateUserTest() {
        UserPayload user=new UserPayload("Guru Updated", "Senior QA");
        Response response=UserEndpoints.updateUser(2, user);
        AssertionUtils.verifyStatusCode(response, 200);
        AssertionUtils.verifyField(response, "name", "Guru Updated");
    }
    @Test
    public void deleteUserTest() {
        Response response=UserEndpoints.deleteUser(2);
        AssertionUtils.verifyStatusCode(
                response,
                204);
    }
}