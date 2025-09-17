package Post_RequestType;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.Random;

import org.testng.annotations.Test;

import PojoClassUtility.ProjectPojo;
import PojoClassUtility.ShoppersStackPOJO;
import io.restassured.http.ContentType;

public class PostReq_via_PojoClassTest {
	@Test
	public void PostDataToServer() {

		
		//Create an Object to PojoCLass
		Random random = new Random();
		int ran = random.nextInt(500000);
		ProjectPojo pObj = new ProjectPojo("Banana"+ran, "Created", "Deepak");
		given()
		.contentType(ContentType.JSON).body(pObj)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().assertThat().statusCode(201).log().all();
		


	}

}
