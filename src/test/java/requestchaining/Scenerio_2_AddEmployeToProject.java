package requestchaining;

import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.EmployePojo;
import pojoclass.utility.ProjectPojo;

public class Scenerio_2_AddEmployeToProject {

	@Test
	public void sampleTest() {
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
		.and()
		.assertThat().body("msg", Matchers.equalTo("Successfully Added"))
		.log().all();
	
		//Capture project name form the response
		String projectName=resp.jsonPath().get("projectName");
		System.out.println(projectName);
		
		//API-2 add employe to same project
		//String designation, String dob, String email, String empName, double experience, String mobileNo,String project, String role, String username
		EmployePojo empObj=new EmployePojo("QA","12/07/1997","abc@gmail.com","Ashu_"+randNum,18,"9838692168",
								projectName, "ROLE_EMPLOYEE","Ashu_"+randNum);
		given()
			.contentType(ContentType.JSON)
			.body(empObj)
		.when()
			.post("http://49.249.28.218:8091/employees")
		.then()
		   	.assertThat().statusCode(201)
		   	.log().all();
		
		
	}
}
