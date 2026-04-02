package petStore_Pojo;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.*;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreatePet_UsingHashMap {

    @Test
    public void createPet() {

        
        HashMap<String, Object> category = new HashMap<>();
        category.put("id", 1);
        category.put("name", "Dog");

        
        HashMap<String, Object> tag = new HashMap<>();
        tag.put("id", 1);
        tag.put("name", "Friendly");

        
        List<String> photoUrls = new ArrayList<>();
        photoUrls.add("url1");

       
        List<HashMap<String, Object>> tags = new ArrayList<>();
        tags.add(tag);

      
        HashMap<String, Object> pet = new HashMap<>();
        pet.put("id", 100);
        pet.put("category", category);
        pet.put("name", "doggie");
        pet.put("photoUrls", photoUrls);
        pet.put("tags", tags);
        pet.put("status", "available");

        given()
            .contentType(ContentType.JSON)
            .body(pet)

        .when()
            .post("https://petstore.swagger.io/v2/pet")

        .then()
            .log().all()
            .statusCode(200)
            .body("name", equalTo("doggie"))
            .body("status", equalTo("available"))
            .time(lessThan(5000L));
    }
}