package automation_Exercise;

import io.restassured.RestAssured;

public class SearchAProduct {

	public static void main(String[] args) {

		RestAssured
		.given()
		.formParam("search_product", "top")

		.when()
		.post("https://automationexercise.com/api/searchProduct")

		.then()
		.statusCode(200)
		.log().all();
	}
}