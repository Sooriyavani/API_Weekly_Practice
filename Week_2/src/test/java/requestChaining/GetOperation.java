package requestChaining;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetOperation {

    @Test(dependsOnMethods = "RequestChaining.CreateProject1.createProject")
    public void getProject() {
    	String project_Id=CreateProject1.project_Id;
    	System.out.println(CreateProject1.project_Id);

        given()
            .pathParam("pId",project_Id)

        .when()
            .get("http://49.249.28.218:8091/projects/{pId}")

        .then()
            .log().all()
            .statusCode(200);
    }
}