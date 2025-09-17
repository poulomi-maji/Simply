package Post_RequestType;

import static java.util.HashMap.*;
import java.util.HashMap;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

public class PostReq_vai_HashmapTest {
	
	@Test
	public void postDataToServer(){
		HashMap<String, Object> map = new HashMap();
		
		map.put("createdBy", "Deepak");
		map.put("status", "Completed");
		//map.put("teamSize", 10);
		map.put("projectName", "Orange_23456789");
		
		given()
		.contentType(ContentType.JSON)
		.body(map)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}

}
