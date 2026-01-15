package RequestResponseSpecification;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationTest {
	
	@Test
	public void reqSpecTest() {
		RequestSpecification requestSpec = RestAssured.given().log().all()
					.baseUri("https://jsonplaceholder.typicode.com")
					.header("Content-Type", "application/json");
		
		//1. 
		requestSpec.get("/posts")
					.then().log().all()
					.statusCode(200);
		
		//2. 
		requestSpec.get("/comments")
					.then().log().all()
					.statusCode(200);
		
		//3.
		requestSpec
				.body("{\r\n"
						+ "  id: 101,\r\n"
						+ "  title: 'foo',\r\n"
						+ "  body: 'bar',\r\n"
						+ "  userId: 1\r\n"
						+ "}")
				.post("/posts")
				.then().log().all();
		
	}
	
	
}
