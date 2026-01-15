package RequestResponseSpecification;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class GetUserAndMultipleUserWithITest {
	
	RequestSpecification requestSpec;
	@BeforeMethod
	public void setUp()
	{
		 requestSpec = RestAssured.given().log().all()
					.baseUri("https://gorest.co.in")
					.header("Content-Type", "application/json")
					.header("Authorization", "Bearer 3439b07d3657f6daf00a0e51e65b76258777891461b888a389d08132c1ecefea");
	}
	
	@Test
	public void getUsersTest() {
		
		requestSpec.when()
			.get("/public/v2/users")
			.then()
			.statusCode(200);
	}

	@Test
	public void getSingleUserTestWithId()
	{
		
		requestSpec.when()
				.get("/public/v2/users/8325236")
				.then()
				.statusCode(200);
	}
}
