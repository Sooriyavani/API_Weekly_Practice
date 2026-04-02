package crudOperations_PetStore;

import io.restassured.RestAssured;

public class AddNewPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestBody = "\r\n"
				+ "{\r\n"
				+ "    \"id\": 101,\r\n"
				+ "    \"category\": {\r\n"
				+ "        \"id\": 1,\r\n"
				+ "        \"name\": \"Bird\"\r\n"
				+ "    },\r\n"
				+ "    \"name\": \"Birdiee\",\r\n"
				+ "    \"photoUrls\": [\r\n"
				+ "        \"https://petstore.swagger.io/v2/pet/1/uploadImage\"\r\n"
				+ "    ],\r\n"
				+ "    \"tags\": [\r\n"
				+ "        {\r\n"
				+ "            \"id\": 1,\r\n"
				+ "            \"name\": \"friendly\"\r\n"
				+ "        }\r\n"
				+ "    ],\r\n"
				+ "    \"status\": \"available\"\r\n"
				+ "}\r\n";
		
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
