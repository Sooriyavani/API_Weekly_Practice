package dummy_API;

import io.restassured.RestAssured;

public class GetEmployeesByID {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        RestAssured.given()
		
		.when()
		.get("https://dummy.restapiexample.com/api/v1/employee/20")
		
		
		.then()
		.statusCode(200)
		.log().all();

	}

}
