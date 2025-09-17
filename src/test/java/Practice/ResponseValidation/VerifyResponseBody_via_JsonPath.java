package Practice.ResponseValidation;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;


import static io.restassured.RestAssured.*;

import java.util.List;

public class VerifyResponseBody_via_JsonPath {
	
	@Test
	public void sampleTest1() {
		 Response resp = given()
				.get("http://49.249.28.218:8091/projects-paginated");
		 resp.then().log().all();
		 resp.then().assertThat().body("numberOfElements", Matchers.equalTo(20) );
		 
		 int data = resp.jsonPath().get("numberOfElements");
		 System.out.println(data);
		 //Assert.assertEquals(DEFAULT_URL_ENCODING_ENABLED, null)
		 
		 boolean data1 = resp.jsonPath().get("pageable.sort.sorted");
		 //System.out.println(data1);
		 resp.then().assertThat().body("pageable.sort.sorted", Matchers.equalTo(false));
		 
		 String data3 = resp.jsonPath().get("content[0].projectId");
		// System.out.println(data3);
		 resp.then().assertThat().body("content[0].projectId", Matchers.equalTo("TY_RPOJ_98789778"));
		 
		 //for JsonPath we cannot use .content[*].projectid, so we go for normal content.
		 List<String> list = resp.jsonPath().get("content.projectId");
		 System.out.println(list);
		
	}

}
