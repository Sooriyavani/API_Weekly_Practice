package requestChaining;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;

public class CreateProject1 {

    public static String project_Id;

    @Test
    public void createProject() {

        File json_file = new File("./src/test/resources/CreateProject_data.json");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(json_file)

        .when()
                .post("http://49.249.28.218:8091/addProject");

        response.then().log().all();

        project_Id = response.jsonPath().getString("projectId");

        System.out.println("Created Project ID: " + project_Id);
    }
}