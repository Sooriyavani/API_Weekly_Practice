package ninza_HRM;

import io.restassured.RestAssured;

public class GetProject {

	public static void main(String[] args) {

		RestAssured
		.given()

		.when()
		.get("http://49.249.28.218:8091/project/NH_PROJ_2920")

		.then()
		.statusCode(200)
		.log().all();
	}
}