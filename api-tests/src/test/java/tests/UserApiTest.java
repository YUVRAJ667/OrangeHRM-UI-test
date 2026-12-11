package tests;

import base.ApiBaseTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserApiTest extends ApiBaseTest {

    @Test
    public void getExistingUserReturnsExpectedFields() {
        given()
            .when()
                .get("/users/1")
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", not(emptyOrNullString()))
                .body("email", containsString("@"));
    }

    @Test
    public void getNonExistingUserReturnsNotFound() {
        given()
            .when()
                .get("/users/999999")
            .then()
                .statusCode(404);
    }

    @Test
    public void createPostReturnsCreatedResponse() {
        given()
            .contentType("application/json")
            .body("{\"title\":\"QA assignment test\",\"body\":\"Created by Rest Assured\",\"userId\":1}")
            .when()
                .post("/posts")
            .then()
                .statusCode(201)
                .body("title", equalTo("QA assignment test"))
                .body("userId", equalTo(1))
                .body("id", notNullValue());
    }
}
