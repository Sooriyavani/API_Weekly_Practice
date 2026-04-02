package requestChaining;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateOperation {

    @Test(dependsOnMethods = "RequestChaining.CreateProject1.createProject")
    public void updateProjectById() {
        // Use the static variable from the first class
        String projectId = CreateProject1.project_Id;

        if (projectId == null) {
            throw new RuntimeException("Project ID is null. Make sure createProject() ran successfully.");
        }

        // Build the updated request body
        String updatedBody = "{\n" +
                "  \"createdBy\": \"updatedUser1\",\n" +
                "  \"projectName\": \"UpdatedProjectName\",\n" +
                "  \"status\": \"completed\",\n" +
                "  \"teamSize\": 0\n" +
                "}";

        Response res = RestAssured.given()
                .contentType(ContentType.JSON)
                .pathParam("pid", projectId)
                .body(updatedBody)
        .when()
                .put("http://49.249.28.218:8091/project/{pid}");

        System.out.println("Update response: " + res.prettyPrint());

        // Extract and verify updated fields
        String projectName = res.jsonPath().getString("projectName");
        String status = res.jsonPath().getString("status");

        System.out.println("Updated Project Name: " + projectName);
        System.out.println("Updated Status: " + status);
    }
}