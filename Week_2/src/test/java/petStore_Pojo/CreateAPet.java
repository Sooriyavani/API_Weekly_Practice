package petStore_Pojo;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Arrays;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class CreateAPet {

    @Test
    public void createPet() {

        Category c = new Category();
        c.setId(1);
        c.setName("Dog");

        Tag t = new Tag();
        t.setId(1);
        t.setName("Friendly");

        Pet p = new Pet();
        p.setId(100);
        p.setCategory(c);
        p.setName("doggie");
        p.setPhotoUrls(Arrays.asList("url1"));
        p.setTags(Arrays.asList(t));
        p.setStatus("available");

        given()
            .contentType(ContentType.JSON)
            .body(p)

        .when()
            .post("https://petstore.swagger.io/v2/pet")

        .then()
            .log().all()
            .assertThat()
            .statusCode(200)
            .statusLine(containsString("HTTP"))
            .contentType(ContentType.JSON)
            .body("name", equalTo("doggie"))
            .body("status", equalTo("available"))
            .body("category.name", equalTo("Dog"))
            .body("tags[0].name", equalTo("Friendly"))
            .time(lessThan(5000L));
    }
}