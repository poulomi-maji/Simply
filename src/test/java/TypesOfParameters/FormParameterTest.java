package TypesOfParameters;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class FormParameterTest {
	
	@Test
	public void sampleTest() {
		given()
			.formParam("teamSize", 10)
//			.queryParam("teamSize", 10)
//			.log().all()
		.when()
			.get("http://49.249.28.218:8091/project")
		.then()
		.log().all();
	}

}
