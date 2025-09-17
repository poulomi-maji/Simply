package RequestChaining;

import static io.restassured.RestAssured.*;
import java.util.Random;
import org.testng.annotations.Test;
import PojoClassUtility.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Scenario_1_Delete_Project {
	
	@Test
	public void PostDataToServer() {

		
		//Create an Object to PojoCLass
		Random random = new Random();
		int ran = random.nextInt(50000);
		//API-1 ==> add a project in side server
		ProjectPojo pObj = new ProjectPojo("Airtel_"+ran, "Created", "Deepak");
	
	 Response resp = given()
		.contentType(ContentType.JSON).body(pObj)
		.when().post("http://49.249.28.218:8091/addProject");
		resp.then().assertThat().statusCode(201).log().all();
		
		//Capture projectName from the from the response
		String projectId = resp.jsonPath().get("projectId");
		System.out.println(projectId);
		
		//API-2 ==> delete Project
		given()
		.delete("http://49.249.28.218:8091/project/"+projectId)
		.then()
		.log().all();
		
		
	}


}
