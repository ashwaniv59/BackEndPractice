package practice.responseValidation;

import static io.restassured.RestAssured.given;

import java.util.concurrent.TimeUnit;

import static org.hamcrest.Matcher.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class VerifyResponseTimeTest {
	
	@Test
	public void verifyResponseTimeTest() {
		Response resp = given()
				.get("http://49.249.28.218:8091/projects");
			resp.then().log().all();
			long timeTaken = resp.time();
			long timeTakenSec = resp.timeIn(TimeUnit.SECONDS);
			System.out.println(timeTaken);
			System.out.println(timeTakenSec);
			
			//resp.then().assertThat().time(lessThan(1200L));
			//resp.then().assertThat().time(greaterThan(300L));
			resp.then().assertThat().time(allOf(greaterThan(500L),lessThan(2000L)));
			resp.then().assertThat().time(both(lessThan(2000L)).and(greaterThan(300L)));	
	}

}
