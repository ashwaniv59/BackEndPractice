package com.sample.crud.withbdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForCompleteUpdateTest {

	@Test
	public void updateDataToServer() {
		
		JSONObject jsonObj=new JSONObject();
		
		jsonObj.put("createdBy","jhon11222345");
		jsonObj.put("status","ON Going");
		jsonObj.put("teamSize",0);
		jsonObj.put("projectName","ashu211123");
		
		given()
			.contentType(ContentType.JSON)
			.body(jsonObj.toJSONString())
		.when()
			.put("http://49.249.28.218:8091/project/NH_PROJ_329")
			.then()
				.assertThat().statusCode(200)
				.log().all();
			
	}
	
}
