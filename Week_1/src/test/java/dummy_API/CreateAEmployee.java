package dummy_API;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateAEmployee {

	public static void main(String[] args) {

		String body = "{ \"name\":\"test1\", \"salary\":\"1232\", \"age\":\"21\" }";

		RestAssured.given()
			.contentType(ContentType.JSON)
			.body(body)

		.when()
			.post("https://dummy.restapiexample.com/api/v1/create")

		.then()
			.statusCode(200)
			.log().all();
	}
}