package parameters;


	import org.testng.annotations.Test;

	import io.restassured.RestAssured;
	//import io.restassured.http.ContentType;

	public class PathParameter {
		@Test
		public void getParticularProjectById() {
			RestAssured.given()
			.pathParam("projectId", "NH_PROJ_2418")
			
			.when()
			.get("http://49.249.28.218:8091/project/{projectId}")
			
			.then()
			.log().all();
		}
	}


