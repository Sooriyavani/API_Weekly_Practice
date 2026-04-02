package crudOperations_PetStore;
import io.restassured.*;
public class FindById {

	public static void main(String[] args) {
		//Pre-Conditions
		RestAssured.given()
		
		//HTTP Method
		
		.when()
		   .get("https://petstore.swagger.io/v2/pet/1")
		   
		 //Response
		   
		   .then()
		    .statusCode(200)
		      .log().all();

	}

}
