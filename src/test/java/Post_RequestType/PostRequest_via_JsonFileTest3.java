package Post_RequestType;

import java.io.File;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;

public class PostRequest_via_JsonFileTest3 {
	
	@Test
	public void PostDataToServer() {
		
		File fileObj = new File("./PROJ.json");
		
		given()
		.contentType(ContentType.JSON).body(fileObj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
		
		
	}
}
