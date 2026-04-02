package automation_Exercise;

import io.restassured.RestAssured;

public class UpdateAUser {
	public static void main(String args[]) {
		RestAssured.given()
		
		.formParam("name", "Henna")
		.formParam("email", "henna123@gmail.com")
		.formParam("password", "12345")
		
		.when()
		.put("https://automationexercise.com/api/updateAccount")

		.then()
		.log().all();
	}
}