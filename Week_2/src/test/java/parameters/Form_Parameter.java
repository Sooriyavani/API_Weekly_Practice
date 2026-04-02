package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Form_Parameter {
	
	@ Test
	
	public void PostPetById() {
		RestAssured.given()
		.pathParam("PetId",1 )
		.formParam("name","Pookiee")
		.formParam("status", "available")
		
		.when()
		.post("https://petstore.swagger.io/v2/pet/{PetId}")
		
		.then()
		.log().all();
	}

}


