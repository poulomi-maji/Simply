package encryption;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UpdatePayinfoViaAESEncription {
	
	@Test
	public void sampleTest() throws Exception {
		EncrypAndDecryptUtility ed = new EncrypAndDecryptUtility();
		String jBody = "{ \"employee\": { \"empId\":\"NH_04408\", \"designation\": \"string\", \"dob\": \"dd/MM/yyyy\", \"email\": \"string\", \"empName\": \"Ganesh1525\", \"experience\": 0, \"mobileNo\": \"string\", \"project\": \"string\", \"role\": \"string\", \"username\": “string” }, \"basicPlusVda\": 0, \"hra\": 5000, \"insurance\": 3000, \"lta\": 2000, \"lwf\": 2000, \"netPay\": 50000, \"payroll_id\": 0, \"pf\": 0, \"pt\": 0, \"stat_bonus\": 0, \"status\": “Active/Disabled” }";
		String jReqBody = ed.encrypt(jBody, "Ac03tEam@j!tu_#1");
		System.out.println(jReqBody);
		 Response resp = given()
				 .body(jReqBody)
				 .when()
				 .put("http://49.249.28.218:8091/payroll");
		 resp.then().log().all();
		 
		String respBody = ed.decrypt(resp.getBody().asString(), "Ac03tEam@j!tu_#1");
		System.out.println(respBody);
	}
	

}
