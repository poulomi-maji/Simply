package TypesOfParameters;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class PathParameterTest {
	
	@Test
	public void sampleTest() {
		given()
			.pathParam("projectId", "TY_RPOJ_98788786786")
			.log().all()
		.when()
			.get("http://49.249.28.218:8091/project/{projectId}")
	
		.then()
		.log().all();
	}

}
