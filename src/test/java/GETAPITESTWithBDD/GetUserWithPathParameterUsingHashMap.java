package GETAPITESTWithBDD;
import static io.restassured.RestAssured.*;
import org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import java.util.*;
public class GetUserWithPathParameterUsingHashMap 
{
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI="https://reqres.in";
	}
	
	@Test
	public void getUserWithPathParmaterUsingHashMapTest() {
		//    https://reqres.in
		//    /api
		//    /users
		// ?page=2
		
		
		Map<String ,String> pathParamMap = new HashMap<String,String>();
		
		pathParamMap.put("firstpath", "api");
		pathParamMap.put("secondpath", "users");
		
		given().log().all()
			.log().all()
		    .header("Accept", "application/json")
		    .header("Content-Type", "application/json")
		    .pathParams(pathParamMap)
		    .queryParam("page", 2)
					.when()	
						.get("/{firstpath}/{secondpath}")
							.then().log().all()
								.assertThat()
									.statusCode(200);
		
	}
}
