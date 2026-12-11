package PostRequests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import HttpMethod.Pojo_PostRequest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class PostRequestWay {

	
	@Test
	public void testPostUsingHashMap() {
	// Creating the data map
	HashMap data = new HashMap();
	data.put("name", "Scott");
	data.put("location", "France");
	data.put("phone", "123456");

	// Creating an array for courses
	String courseArr[] = { "C", "C++" };
	data.put("courses", courseArr);

	// Sending the POST request
	given()
	    .contentType("application/json")
	    .body(data)
	.when()
	    .post("http://localhost:3000/students")
	.then()
	    .statusCode(201)
	    .body("name", equalTo("Scott"))
	    .body("courses[0]", equalTo("C"))
	    .header("Content-Type", "application/json; charset=utf-8")
	    .log().all();
	}
	
	
	@Test
	public void testPostUsingJsonLibrary() {
	// Creating the data using JSONObject
	JSONObject data = new JSONObject();
	data.put("name", "Scott");
	data.put("location", "France");
	data.put("phone", "123456");

	// Creating an array for courses
	String courseArr[] = { "C", "C++" };
	data.put("courses", courseArr);

	// Sending the POST request with .toString()
	given()
	    .contentType("application/json")
	    .body(data.toString())
	.when()
	    .post("http://localhost:3000/students")
	.then()
	    .statusCode(201)
	    .body("name", equalTo("Scott"))
	    .body("courses[0]", equalTo("C"))
	    .header("Content-Type", "application/json; charset=utf-8")
	    .log().all();
	}
	
	
	@Test
	public void testPostUsingPojo() {
	// Create and populate the POJO
	Pojo_PostRequest data = new Pojo_PostRequest();
	data.setName("Scott");
	data.setLocation("France");
	data.setPhone("123456");

	String courseArr[] = { "C", "C++" };
	data.setCourses(courseArr);

	// Sending the POST request
	given()
	    .contentType("application/json")
	    .body(data)
	.when()
	    .post("http://localhost:3000/students")
	.then()
	    .statusCode(201)
	    .body("name", equalTo("Scott"))
	    .body("courses[0]", equalTo("C"))
	    .log().all();
	}
	
	@Test
	public void testPostUsingExternalFile() throws FileNotFoundException {
	// Open the external file
	File f = new File(".\body.json");

	// Read the file and create a JSON object
	FileReader fr = new FileReader(f);
	JSONTokener jt = new JSONTokener(fr);
	JSONObject data = new JSONObject(jt);

	// Sending the POST request
	given()
	    .contentType("application/json")
	    .body(data.toString())
	.when()
	    .post("http://localhost:3000/students")
	.then()
	    .statusCode(201)
	    .body("name", equalTo("Scott"))
	    .body("courses[0]", equalTo("C"))
	    .log().all();
	}
	
}
