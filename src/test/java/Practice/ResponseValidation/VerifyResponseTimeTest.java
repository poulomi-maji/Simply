package Practice.ResponseValidation;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

public class VerifyResponseTimeTest {
	
	//Verify Response time
	
	@Test
	public void verifyHeader() {
		Response resp = given()
				.get("http://49.249.28.218:8091/projects");
		resp.then().log().all();
		long timeTaken = resp.time();
		Object timeTakenSec = resp.timeIn(TimeUnit.SECONDS);
		System.out.println(timeTaken);
		System.out.println(timeTakenSec);
		
		//time return type is matcher beacuse everytime the time differs.
		//Lessthan
		resp.then().assertThat().time(Matchers.lessThan(9000L));  //L= Long Datatype
		//Greater than
		resp.then().assertThat().time(Matchers.greaterThan(300L));
		//Both
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(9000L)).and(Matchers.greaterThan(300L)));
	}

}
