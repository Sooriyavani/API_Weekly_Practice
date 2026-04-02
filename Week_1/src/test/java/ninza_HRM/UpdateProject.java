package ninza_HRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//PRE-condition
		RestAssured
		.given()
			.contentType(ContentType.JSON)
			.body("{\r\n"
					+ "        \"projectId\": \"NH_PROJ_2920\",\r\n"
					+ "        \"projectName\": \"Task2\",\r\n"
					+ "        \"teamSize\": 0,\r\n"
					+ "        \"createdBy\": \"HELLO\",\r\n"
					+ "        \"createdOn\": \"06/03/2026\",\r\n"
					+ "        \"status\": \"OnGoing\"\r\n"
					+ "    }")

		.when()
			.put("http://49.249.28.218:8091/project/NH_PROJ_2920")

		.then()
			.statusCode(200)
			.log().all();
	}
}