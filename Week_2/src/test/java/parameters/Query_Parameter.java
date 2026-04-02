package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Query_Parameter {
	
	@Test
	
	public void getPetStatus() {
		RestAssured.given()
		
		.queryParam("status","pending")
		
		.when()
		.get("https://petstore.swagger.io/v2/pet/findByStatus")
		
		.then()
		.log().all();
	}

}
