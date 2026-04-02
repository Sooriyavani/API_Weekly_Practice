package dummy_API;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateARecord {

	public static void main(String[] args) {

		String body = "{ \"name\":\"test09\", \"salary\":\"122\", \"age\":\"21\" }";

		RestAssured.given()
			.contentType(ContentType.JSON)
			.body(body)

		.when()
			.put("	https://dummy.restapiexample.com/api/v1/update/21")

		.then()
			.statusCode(200)
			.log().all();
	}
}