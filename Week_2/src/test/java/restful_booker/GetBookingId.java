package restful_booker;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetBookingId {
	
	@Test
	
	public void getbookingid() {
		given()
		
		.when()
		.get("https://restful-booker.herokuapp.com/booking")
		
		.then()
		.log().all()
		.assertThat()
		.statusCode(200)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
		
	}

}
