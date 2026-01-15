package GETAPITESTWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.BeforeMethod;
import java.util.*;

public class GetProductCountfakerAPI
{
	@BeforeMethod
	public void setUp() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
	}
	
	@Test
	public void getAllUsers() {
		
		
			when()
				.get("/products")
					.then()
						.assertThat()
							.statusCode(200)
								.and()
									.body("$.size()",equalTo(20));
		
		
	}
}