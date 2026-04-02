package crudOperations_PetStore;

import io.restassured.RestAssured;

public class AddPetToStore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String requestBody = "{\n" +
				"  \"id\": 101,\n" +
				"  \"category\": {\n" +
				"    \"id\": 1,\n" +
				"    \"name\": \"Bird\"\n" +
				"  },\n" +
				"  \"name\": \"Birdiee\",\n" +
				"  \"photoUrls\": [\"https://petstore.swagger.io/v2/pet/1/uploadImage\"],\n" +
				"  \"tags\": [\n" +
				"    {\n" +
				"      \"id\": 1,\n" +
				"      \"name\": \"friendly\"\n" +
				"    }\n" +
				"  ],\n" +
				"  \"status\": \"available\"\n" +
				"}";

		RestAssured.baseURI = "https://petstore.swagger.io/v2";

		RestAssured
		.given()
			.header("Content-Type", "application/json")
			.body(requestBody)

		.when()
			.post("/pet")

		.then()
			.statusCode(200)
			.log().all();
	}
}
	
