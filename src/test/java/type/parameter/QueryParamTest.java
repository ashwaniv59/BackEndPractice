package type.parameter;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;



public class QueryParamTest {
	@Test
	public void SampleTest() {
		given()
			.queryParam("teamSize", 0)
			.when()
				.get("http://49.249.28.218:8091/project/{projectId}")
			.then()
				.log().all();
			
	
	}
	
	
}
