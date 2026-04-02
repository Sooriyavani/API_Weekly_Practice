package automation_Exercise;

import io.restassured.RestAssured;

public class DeleteVerifyLogin {

	public static void main(String[] args) {

		RestAssured
		.given()

		.when()
		.delete("https://automationexercise.com/api/verifyLogin")

		.then()
		.statusCode(200)
		.log().all();
	}
}