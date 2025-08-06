package com.sample.crud.withbdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForPartialUpdateTest {

@Test
public void updateDataToServer() {
		
		
		JSONObject jsonObj=new JSONObject();
	
		jsonObj.put("projectName","ashu12344456");
		 
		
		given()
			.contentType(ContentType.JSON)
			.body(jsonObj.toJSONString())
		.when()
			.patch("http://49.249.28.218:8091/project/NH_PROJ_329")
		.then()
			.log().all();
			
		//("http://49.249.28.218:8091/project/NH_PROJ_307");
		
		
	}

	
	
}
