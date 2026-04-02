package parameters;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class FormParameterUsing_Image {

	@Test
	public void Upload_Image() {
		
		File imgfile= new File("C:\\Users\\ADMIN\\Pictures\\Screenshot 2026-03-06 112953.png");
		RestAssured.given()
		.pathParam("petId",1 )
		.formParam("additionalMetadata", "Bird")
		.multiPart("file",imgfile)
		.contentType("multipart/form-data")
		
		.when()
		.post("https://petstore.swagger.io/v2/pet/{petId}/uploadImage")
		
		.then()
		.log().all();
	}

}



