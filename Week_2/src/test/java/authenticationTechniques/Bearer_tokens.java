package authenticationTechniques;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class Bearer_tokens {

    @Test
    public void bearerAuthTest() {

        given()
           // .header("Authorization", "Bearer myToken123")
        .auth().oauth2("Bearer myToken123")
            

        .when()
            .get("https://httpbin.org/bearer")

        .then()
            .assertThat()
            .statusCode(200)
            .statusLine(org.hamcrest.Matchers.containsString("HTTP"))
            .time(org.hamcrest.Matchers.lessThan(5000L))
            .log().all();
    }
}