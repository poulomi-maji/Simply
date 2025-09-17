package TypesOfParameters;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class QueryParameterTest2 {
	
	@Test
	public void sampleTest() {
		given()
			
			//.queryParam("teamSize", 10)
		.when()
			.get("http://49.249.28.218:8091/project?projectId=TY_RPOJ_98788786786")
		.then()
		.log().all();
	}

}
