package type.parameter;

import static io.restassured.RestAssured.*;

public class PramParameter {

	public void SampleTest() {
		given()
			.param("projectId", "NH_PROJ_091")
			.when()
				.get("http://49.249.28.218:8091/project/{projectId}")
			.then()
				.log().all();
	}
	
	
}
