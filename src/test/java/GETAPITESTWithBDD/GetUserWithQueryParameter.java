package GETAPITESTWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetUserWithQueryParameter 
{
	@BeforeMethod
	public void setUp() {
		
		RestAssured.baseURI ="https://gorest.co.in";
		
	}
	
	@Test
	public void getsingleUserTestWithQueryParamter () {
		
		given().log().all()
			.header("authorization","Bearer 46be6484eedded72687a30097f56dd6c75eab081caf517e7139c75699178c44e")
				.queryParam("name", "PW")
					.queryParam("status", "active")
						.when()
						.get("/public/v2/users")
							.then().log().all()	
								.assertThat().statusCode(200)
									.and()
										.contentType(ContentType.JSON);
				
		
	}
	

}
