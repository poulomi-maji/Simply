//package RequestChaining;
//
//import static io.restassured.RestAssured.baseURI;
//
//import java.util.Random;
//
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//public class Scenario_4_CreateOrderWithPaymentNimbbl {
//	
//	public static void main(String[] args) {
//		
//		//https://nimbbl.biz/docs/api-refernces/introduction/
//		
//		//set base URI
//		 baseURI = "https://api.nimbbl.tech/";
//		 
//		 System.out.println("******************************Authorization POST Request**********************************");
//		 //Suthorization POST request to generate the token
//		 String accessKey = "access_key_pKx7rWVgVpbXQvq2";
//		 String accessSecret = "access_secret_DX3w55VKAkXbx7aB";
//		 
//		String authorizationRequestBody = "{\"access_key\":\""+accessKey+"\",\"access_secret\":\""+accessSecret+"\"}";
//			Response authorizationResponseBody	= given()
//				 								.body(authorizationRequestBody)
//				 								.contentType(ContentType.JSON)
//				 								.post("/api/v3/generate-token");
//		 authorizationResponseBody.then()
//		 						  .log().all();
//		 
//		 String bearerToken = authorizationResponseBody.jsonPath().get("token");
//		 
//		 System.out.println("********************************Create an Order POST Request**********************************");
//		 //Create an order POST Request
//		 String invoiceId = "Inv_"+new Random().nextInt();
//		String createOrderResponseBody = "{\"amount_before_tax\":2100,\"text\":105,\"total_amount\":2205,\"user\":{\"email\":\"wonderwomen@"
//		 Response createOrderResponseBody = given()
//		 									.header("Authorization","Bearer "+bearerToken)
//		 									.body(createOrderResponseBody)
//		 									.contentType(ContentType.JSON)
//		 									.post("/api/v3/create-order");
//		createOrderResponseBody.then().log().all();
//	String orderId=createOrderResponseBody.jsonPath().get("order_id");
//	String userToken=createOrderResponseBody.jsonPath().get("user.token");
//		
//	System.out.println("********************************Initiate payment Post request********************************");
//	//initiate payment POST request
//	LinkedHashMap<String, String>
//		
//		 							
//	}
//
//}
