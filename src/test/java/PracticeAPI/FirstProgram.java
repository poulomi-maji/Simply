package PracticeAPI;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class FirstProgram {
	@Test
	public void FirstProgramReqResTest() {
//		Response resp = RestAssured.get("https://reqres.in/api/users?page=2");
//		System.out.println(resp.prettyPrint());
		
		//Method Chaining + static import
		//get("https://reqres.in/api/users?page=2").prettyPrint();
		
		
		get("https://reqres.in/api/users?page=2")
		.then()
		.log()
		.all();
	}

}
