package requestBody;


import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBody_FromExternalFile {
	
	@Test
	
	public void createProject() {
		//CreateProject obj=new CreateProject("ABCFGH","HRM","ongoing",0);
		
	File json_file=new File("./src/test/resources/CreateProject_data.json");
		
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(json_file)

		
		//HTTP Method
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		//Response Section
		.then()
		.log().all();
		
	}

}
