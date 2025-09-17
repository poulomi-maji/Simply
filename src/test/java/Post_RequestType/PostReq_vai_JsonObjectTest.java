package Post_RequestType;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

import io.restassured.http.ContentType;

public class PostReq_vai_JsonObjectTest {
	
	@Test
	public void postDataToServer() {
		JSONObject jsonObj = new JSONObject();
		//HashMap jsonObj = new HashMap();
		
		jsonObj.put("createdBy", "Deepak");
		jsonObj.put("status", "Created");
		//jsonObj.put("teamSize", 10);
		jsonObj.put("projectName", "Orange_str345654");
		
		given()
		.contentType(ContentType.JSON)
		.body(jsonObj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}

}
