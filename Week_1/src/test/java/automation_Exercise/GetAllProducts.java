package automation_Exercise;

import io.restassured.RestAssured;

public class GetAllProducts {

	public static void main(String[] args) {

		RestAssured
		.given()

		.when()
		.get("https://automationexercise.com/api/productsList")

		.then()
		.statusCode(200)
		.log().all();
	}
}