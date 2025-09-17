package com.sample.crud.withBDD;
//
import org.json.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
//
public class SampleTestForCreate_POST_test {                    //POJO --> Plain OLd Java Object
//	
	@Test
	public void postDataToServer() {
		JSONObject jsonObj = new JSONObject();
		jsonObj.put("id", 0);
		jsonObj.put("username", "POLO009");
		jsonObj.put("firstName", "Poulomi");
		jsonObj.put("lastName", "Maji");
		jsonObj.put("email", "polo@gmai.com");
		jsonObj.put("password", "Poulomi123");
		jsonObj.put("phone", "1234567890");
		jsonObj.put("userStatus", "0");
		
	
	RequestSpecification req = RestAssured.given();
	req.contentType(ContentType.JSON);
	req.body(jsonObj.toString());
	
	Response resp = req.post("petstore.swagger.io/v2/user");
	resp.then().log().all();
	resp.then().assertThat().statusCode(403);
	}

}




