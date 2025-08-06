package com.sample.crud.withbdd;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class deleteDataFromServer {
	
	@Test
	public void deleteDatFromServer() {
		
		given()
		.when()
			.delete("http://49.249.28.218:8091/project/NH_PROJ_329")
		.then()
			.assertThat().statusCode(204)
			.log().all();
		
		
	}

}
