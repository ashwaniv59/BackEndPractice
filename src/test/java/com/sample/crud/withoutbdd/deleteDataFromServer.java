package com.sample.crud.withoutbdd;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class deleteDataFromServer {
	
	@Test
	public void deleteDatFromServer() {
		
		Response resp = RestAssured.delete("http://49.249.28.218:8091/project/NH_PROJ_313");
		resp.then().assertThat().statusCode(204);
		resp.then().log().all();
		
	}

}
