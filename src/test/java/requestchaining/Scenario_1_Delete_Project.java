package requestchaining;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import pojoclass.utility.ProjectPojo;

public class Scenario_1_Delete_Project {
	
	@Test
	public void postDataToServer() {
		Random random=new Random();
		int randNum=random.nextInt(5000);
	//API-1==> add a project in side the server
	ProjectPojo	pObj=new ProjectPojo("Ashwani_"+randNum,"Verma","Created",0);
	Response resp=given()
		.contentType(ContentType.JSON)
		.body(pObj)
		.log().all()
	.when()
		.post("http://49.249.28.218:8091/addProject");
	resp.then()
		.assertThat().statusCode(201)
		.log().all();
	
		//Capture project name form the response
		String projectId=resp.jsonPath().get("projectId");
		System.out.println(projectId);
		
		//API-2 delete Project
		Response resp1=given()
			.delete("http://49.249.28.218:8091/project/"+projectId);
		resp1.then()
			.assertThat().statusCode(204)
			.log().all();
		
	}

}
