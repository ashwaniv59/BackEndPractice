package practice.responseValidation;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class VerifyData_complexJsonxpath {

	@Test
	public void sampleTest() {
		Response resp=given()
			.get("http://49.249.28.218:8091/projects-paginated");
		//resp.then().log().all();
		List<String> list=JsonPath.read(resp.asString(), ".content[*].projectName");
		//System.out.println(list);
		for(String data:list) {
			System.out.println(data);
		}
		List<String> list1=JsonPath.read(resp.asString(),".content[*].[?(@.projectName=='Beta_7')].projectId");
		System.out.println(list1.get(0));
	}
	
}
