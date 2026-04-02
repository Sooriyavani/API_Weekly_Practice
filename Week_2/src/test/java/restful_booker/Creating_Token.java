package restful_booker;


	import static org.hamcrest.Matchers.containsString;
	import static org.hamcrest.Matchers.lessThan;

	import org.testng.annotations.Test;

	import io.restassured.http.ContentType;

	import static io.restassured.RestAssured.*;

	public class Creating_Token {
		@Test
		
		public void createToken() {
			given()
			.contentType(ContentType.JSON)
			.body("{\r\n"
					+ "    \"username\":\"admin\",\r\n"
					+ "    \"password\":\"password123\"\r\n"
					+ "}")
			.log().all()
			
			.when()
			.post("https://restful-booker.herokuapp.com/auth")
			
			.then()
			.log().all()
			.assertThat()
			.statusCode(200)
			.statusLine(containsString("HTTP"))
			.time(lessThan(5000L));
			
		}

	}

