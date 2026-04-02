package ninza_HRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateAPost {

	public static void main(String[] args) {
		
		RestAssured
		.given()
			.contentType(ContentType.JSON)
			.body("{\n"
					+ "\"createdBy\":\"Henna\",\n"
					+ "\"projectName\":\"Task\",\n"
					+ "\"status\":\"OnGoing\",\n"
					+ "\"teamSize\":0\n"
					+ "}")

		.when()
			.post("http://49.249.28.218:8091/addProject")

		.then()
			.statusCode(201)
			.log().all();
	}
}