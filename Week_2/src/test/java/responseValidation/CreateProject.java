package responseValidation;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;

public class CreateProject {

    @Test
    public void createProjectTest() {

        String body = "{\n" +
                "\"createdBy\":\"Team_1\",\n" +
                "\"projectName\":\"RestAssured_Project\",\n" +
                "\"status\":\"Created\",\n" +
                "\"teamSize\":0\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(body)

        .when()
            .post("http://49.249.28.218:8091/addProject")

        .then()
            .log().all()
            .assertThat()
            .statusCode(201)
            .statusLine(containsString("HTTP"))
            .time(lessThan(5000L));
    }
}