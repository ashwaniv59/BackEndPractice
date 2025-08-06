package com.sample.crud.withoutbdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForCompleteUpdateTest {

	@Test
	public void updateDataToServer() {
		
		JSONObject jsonObj=new JSONObject();
		
		//jsonObj.put("createdBy","jhon12345");
		//jsonObj.put("status","Completed");
		jsonObj.put("teamSize",0);
		jsonObj.put("projectName","abc5");
		
		RequestSpecification req = RestAssured.given();
		req.log().all();
		req.contentType(ContentType.JSON);
		req.body(jsonObj.toJSONString());
		
		Response resp = req.put("http://49.249.28.218:8091/project/NH_PROJ_307");
		resp.then().log().all();
		//resp.then().assertThat().statusCode(200);
	}
	
}
