package responseValidation;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

public class DeleteProject {

    @Test
    public void deleteProjectTest() {

        given()
            .pathParam("projectId", "NH_PROJ_041")

        .when()
            .delete("http://49.249.28.218:8091/project/{projectId}")

        .then()
            .log().all()
            .assertThat()
            .statusCode(204)
            .statusLine(containsString("HTTP"))
            .time(lessThan(5000L));
    }
} 