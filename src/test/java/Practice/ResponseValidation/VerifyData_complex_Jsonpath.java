package Practice.ResponseValidation;

import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyData_complex_Jsonpath {
	
	@Test
	public void sampleTest1() {
		 Response resp = given()
				.get("http://49.249.28.218:8091/projects-paginated");
		// resp.then().log().all();
		 List<String> list = JsonPath.read(resp.asString(),".content[*].projectName");
		 for(String data : list) {
		 System.out.println(data);
		 }
		 List<String> list1 = JsonPath.read(resp.asString(),"content[*].[?(@.projectName=='qwerty12345789')].projectId");
		 String actualProjectID = list1.get(0);
		 Assert.assertEquals(actualProjectID, "TY_RPOJ_98789778");
		 
		 //extract firstProjectID
		 //Db validation
		 //request Chaining

	}

}
