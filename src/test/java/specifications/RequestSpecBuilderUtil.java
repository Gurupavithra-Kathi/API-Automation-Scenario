package specifications;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
public class RequestSpecBuilderUtil {
    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri("https://reqres.in")
                .addHeader("x-api-key", "free_user_3FIlajn5Pl37Ij6tuLaFPEjoZSr")
        		.addHeader("Accept", "application/json")
                .setContentType(ContentType.JSON)  
                .build();
    }
}