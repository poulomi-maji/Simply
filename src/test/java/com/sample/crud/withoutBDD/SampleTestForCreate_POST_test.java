//package com.sample.crud.withoutBDD;
//
//import org.json.JSONObject;
//import org.testng.annotations.Test;
//
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class SampleTestForCreate_POST_test {                    //not working
//	
//	@Test
//	public void postDataToServer() {
//		JSONObject jsonObj = new JSONObject();
//		jsonObj.put("city", "Kolkata");
//		jsonObj.put("country", "India");
//		jsonObj.put("email", "demo@124gmail.com");
//		jsonObj.put("firstName", "Poulomi");
//		
//	RequestSpecification req = RestAssured.given();
//	req.contentType(ContentType.JSON);
//	req.body(jsonObj.toString());
//	
//	Response resp = req.post("https://www.shoppersstack.com/shopping/shoppers");
//	resp.then().log().all();
//	resp.then().assertThat().statusCode(201);
//	}
//
//}


