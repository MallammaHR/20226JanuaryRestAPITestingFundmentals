package GETAPITESTWithBDD;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
 
public class GoRestAPITest {

//	@Test
//	public void goRestAPI() {
//		
//		RestAssured.baseURI ="https://gorest.co.in/";
//		
//		Response response=given().log().all()
//			.header("Authorization","Bearer 46be6484eedded72687a30097f56dd6c75eab081caf517e7139c75699178c44e")
//				.when()
//					.get("public/v2/users/8284030 ");
//		
//		//System.out.println("The response of the goRest is : "+response);
//
//		System.out.println("The status code is : "+response.statusCode());
//		System.out.println("The status line : "+response.statusLine());
//		System.err.println("The status response is : "+response.prettyPrint());
//		
//		Assert.assertEquals((response.statusCode()),200);;
//		Assert.assertTrue(response.statusLine().contains("200 OK"));
//		
//		//fetch the JSON response body
//		JsonPath js=response.jsonPath();
//		
//		//get the id of the string from the response
//		int id =js.getInt("id");
//		System.out.println("The id of the resposne : "+id);
//		Assert.assertEquals(id, 8284030);
//		
//		//get the name of the response from the response
//		String name=js.getString("name");
//		System.out.println("The name of the response is : "+name);
//		Assert.assertEquals(name,"PW Automation Test User");
//
//		//get the status of the User response 		
//		String UserStatus= js.getString("status");
//		System.out.println("The Status line is : "+UserStatus);
//		Assert.assertEquals(UserStatus,"active");
//	
//	}
//	

	@Test
	public void goAllUsersTest() {
		
		RestAssured.baseURI ="https://gorest.co.in/";
		
		Response response=given().log().all()
			.header("Authorization","Bearer 46be6484eedded72687a30097f56dd6c75eab081caf517e7139c75699178c44e")
				.when()
					.get("public/v2/users");
		
		
		Assert.assertEquals(response.statusCode(),200);;
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		System.out.println("satus code :"+response.statusCode());
		System.out.println("Status Line : "+response.statusLine());
		
		response.prettyPrint();
		//fetch the JSON response body
		JsonPath js=response.jsonPath();
		
		//get all the id from the response
		List<Integer> idList=js.getList("id");
		System.out.println("The id's of all the users : "+idList);
		
		//get all the id from the response
		List<String> nameList =js.getList("name");
		System.out.println("The names's of the users : "+nameList);
		
		
	
	}
	
}
