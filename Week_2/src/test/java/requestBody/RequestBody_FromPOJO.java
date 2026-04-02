package requestBody;


	
	import Pojo_classes.CreateProject;
	import org.testng.annotations.Test;

	import io.restassured.RestAssured;
	import io.restassured.http.ContentType;
	
	public class RequestBody_FromPOJO {
		@Test
		
		public void createProject() {
			CreateProject obj=new CreateProject("ABCFGHB","HRM1","ongoing",0);
			
//			File json_file=new File("./src/test/resources/CreateProject_data.json");
			
			RestAssured.given()
			.contentType(ContentType.JSON)
			.body(obj)

			
			//HTTP Method
			.when()
			.post("http://49.249.28.218:8091/addProject")
			
			//Response Section
			.then()
			.log().all();
			
		}

	}




