package assertions;
import io.restassured.response.Response;
import org.testng.Assert;

public class AssertionUtils {

public static void verifyStatusCode(Response response,int expected) {
Assert.assertEquals(response.getStatusCode(),expected);
    }
    public static void verifyField(Response response,String path,String expected) {
Assert.assertEquals(response.jsonPath().getString(path),expected);
    }
}
