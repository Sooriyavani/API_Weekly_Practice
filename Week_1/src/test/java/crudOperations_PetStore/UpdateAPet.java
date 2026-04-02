package crudOperations_PetStore;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class UpdateAPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured
		.given()
			.contentType(ContentType.JSON)
			.body("{\r\n"
					+ "  \"id\": 101,\r\n"
					+ "  \"category\": {\r\n"
					+ "    \"id\": 1,\r\n"
					+ "    \"name\": \"fish\"\r\n"
					+ "  },\r\n"
					+ "  \"name\": \"nemo1\",\r\n"
					+ "  \"photoUrls\": [\r\n"
					+ "    \"string\"\r\n"
					+ "  ],\r\n"
					+ "  \"tags\": [\r\n"
					+ "    {\r\n"
					+ "      \"id\": 1,\r\n"
					+ "      \"name\": \"pet\"\r\n"
					+ "    }\r\n"
					+ "  ],\r\n"
					+ "  \"status\": \"available\"\r\n"
					+ "}")
			
			
			
			.when()
			  .put("https://petstore.swagger.io/v2/pet")
			
			
			
			
			.then()
			.log().all();
		

	}

}
