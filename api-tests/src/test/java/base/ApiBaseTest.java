package base;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;

public class ApiBaseTest {
    @BeforeClass
    public void configureApi() {
        RestAssured.baseURI = System.getenv().getOrDefault(
            "API_BASE_URL",
            "https://jsonplaceholder.typicode.com"
        );
    }
}
