package RequestResponseSpecification;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class GoRestRequestSpecReuseTest {
	
	static RequestSpecification requestSpec;
	@BeforeMethod
	public void setUp() {
		requestSpec = RestAssured.given()
									.baseUri("https://gorest.co.in/")
										.header("Content-Type","application/json")
												.header("authorization","Bearer 3439b07d3657f6daf00a0e51e65b76258777891461b888a389d08132c1ecefea");
	}
	
	
	@Test
	public void getUserTest()
	{
		requestSpec.when()
			.get("public/v2/users")
			.then().log().all()
				.statusCode(200);
		
	}
	
	

}
