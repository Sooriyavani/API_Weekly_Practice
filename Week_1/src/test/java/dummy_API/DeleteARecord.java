package dummy_API;

import io.restassured.RestAssured;

public class DeleteARecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.given()
		
		
		.when()
		.delete("https://dummy.restapiexample.com/api/v1/delete/2")
		
		
		.then()
		.log().all();

	}

}
