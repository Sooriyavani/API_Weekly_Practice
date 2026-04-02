package responseValidation;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;

public class UpdateProject {

    @Test
    public void updateProjectTest() {

        String body = "{\n" +
                "\"createdBy\":\"Team_001\",\n" +
                "\"projectName\":\"Updated_Project\",\n" +
                "\"status\":\"On Going\",\n" +
                "\"teamSize\":0\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(body)
            .pathParam("projectId", "NH_PROJ_041")

        .when()
            .put("http://49.249.28.218:8091/project/{projectId}")

        .then()
            .log().all()
            .assertThat()
            .statusCode(200)
            .statusLine(containsString("HTTP"))
            .time(lessThan(5000L));
    }
}