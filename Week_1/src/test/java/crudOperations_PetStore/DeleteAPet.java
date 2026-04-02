package crudOperations_PetStore;

import io.restassured.RestAssured;

public class DeleteAPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.given()
		
		
		.when()
		  .delete("https://petstore.swagger.io/v2/pet/101")
		
		
		
		
		.then()
		.log().all();
	

		

	}

}
