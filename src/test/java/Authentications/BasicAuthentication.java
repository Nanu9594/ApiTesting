package Authentications;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.ResponseAwareMatcher.*;

import java.util.HashMap;

import org.hamcrest.Matchers.*;

	
public class BasicAuthentication {
	
	@Test
	void basicAuth() {
		
		given()
		
		.auth().basic("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200);
	}
	
	@Test
	void testDigestAuth() {
		
		given()
		
		.auth().digest("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200);
	}
	

	@Test
	void testPreemptiveAuth() {
		
		given()
		
		.auth().preemptive().basic("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200);
	}
	
	@Test
	void testbearerTokenAuth() {
			
		String bearertoken = " ";
			given()
			
			.headers("Authorization", "Enter token")
			.when()
			.get("https://postman-echo.com/basic-auth")
			.then()
			.statusCode(200);
		}
	
	

	@Test
	void testOAuth1Authentication() {
		
		given()
		
		.auth().oauth("consumerkey", "consumerSecret","accesstoken","tokenSecret")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200);
	}
	

	@Test
	void testOAuth2Authentication() {
		
		given()
		
		.auth().oauth2("Enter auth2 token")
		.when()
		.get("https://postman-echo.com/basic-auth")
		.then()
		.statusCode(200);
	}

}
