package HttpMethod;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.ResponseAwareMatcher.*;

import java.util.HashMap;

import org.hamcrest.Matchers.*;



/*
 * given()
 	content type, set cookies, add auth, add param, set headers info
 	
 when()
 	get, post, put, delete
 	
 then()
 	validate status code, extract response, extract headers cookies & response body
 */

public class HttpRequest {
	
	int id;

	@Test
	void getUser() 
	{
		given()
		
		.when()
			.get("https://petstore.swagger.io/v2/store/inventory")
		
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
	
	@Test
	void createUser() 
	{
		HashMap<String, Object> data = new HashMap();
		data.put("id", 0);
		data.put("petId", 0);
		data.put("quantity",0);
		data.put("shipDate","2026-12-09T12:29:10.574Z");
		data.put("status", "placed");
		data.put("complete", true);
		
		id=given()
			.contentType("application/json")
			.body(data)
		
		.when()
			.get("https://petstore.swagger.io/v2/store/order")
		
		.then()
			.statusCode(405)
			.log().all()
			.extract().response().jsonPath().getInt("id");
	}
	
	
	@Test
	void deleteUser() {
		
		given()
		
		.when()
			.delete("https://petstore.swagger.io/v2/store/order/"+id)
			
			
		.then()
			.statusCode(404)
			.log().all();
	
	}
	
	
}
