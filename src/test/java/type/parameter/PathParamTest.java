package type.parameter;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;



public class PathParamTest {
	@Test
	public void SampleTest() {
		given()
			.pathParam("projectId", "NH_PROJ_091")
			.log().all()
			.when()
				.get("http://49.249.28.218:8091/project")
			.then()
				.log().all();
	}
	
	
}
