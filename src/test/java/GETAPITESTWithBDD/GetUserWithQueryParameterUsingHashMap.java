package GETAPITESTWithBDD;
import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

import io.restassured.response.Response;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;                                                                                                                            


public class GetUserWithQueryParameterUsingHashMap {
	
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI ="https://gorest.co.in";
	}

	@Test
	public void getsingleUserTestWithQueryParamterHashMap() {
		
		Map<String,String> userQueryMap = new HashMap<String,String>();
		userQueryMap.put("name","PW");
		userQueryMap.put("status","active");
		userQueryMap.put("gender","female");
		
		given().log().all()
			.header("authorization","Bearer 46be6484eedded72687a30097f56dd6c75eab081caf517e7139c75699178c44e")
				.queryParams(userQueryMap)
						.when()
						.get("/public/v2/users")
							.then().log().all()	
								.assertThat().statusCode(200)
									.and()
										.contentType(ContentType.JSON);
				
		
	}}
