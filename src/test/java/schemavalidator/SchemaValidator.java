package schemavalidator;


import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

public class SchemaValidator {
	
	@Test
	public void verifyJsonSchema() {
		
		File schema=new File("./addProjectSchema.json");
		
		given()
			.get("http://49.249.28.218:8091/project/NH_PROJ_300")
		.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchema(schema));
		
		
		
	}
		

}
