package requestBody;

import java.util.HashMap;

import io.restassured.*;
import io.restassured.http.ContentType;

public class RequestBody_AsHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Object,Object>jb = new HashMap<>();
		
		jb.put("createdBy","ABCDEF");
		jb.put("projName", "pecc1");
		jb.put("status", "completed");
		jb.put("teamsize", 0);
		
		//jb.put("teamSize", 0);
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(PayLoad.CreateAProject())

		
		//HTTP Method
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		//Response Section
		.then()
		.log().all();
		}
 
}