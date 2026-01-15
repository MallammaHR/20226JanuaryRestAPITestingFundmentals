package deleteUserTestWithBDD;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;;
public class DeleteUserTest {
	
	public static String getRandomEmailID()
	{
		return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
	}
	
	@Test 
	public void deleteUserTest() {
		
        RestAssured.baseURI = "https://gorest.co.in";

	
		
		User user = new User("Jhon Smith",getRandomEmailID(),"female","inactive");
		

		//1.POST(201)
		Integer userID = given().log().all()
				.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
		.contentType(ContentType.JSON)
		.body(user)
		.when()
		.post("/public/v2/users")
		.then().log().all()
		.assertThat()
		.statusCode(201)
		.extract()
		.path("id");
		
		System.out.println("The User ID is : "+userID);
		System.out.println("-----------------------------------------------------------------------------");
		
		//2.GET(200)
		given().log().all()
		.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
		.when()
		.get("/public/v2/users/"+userID)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.body("id", equalTo(userID));
		System.out.println("The user ID is same : "+userID);
		
	//3.DELETE(204)
		
		given().log().all()
		.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
		.when()
		.delete("/public/v2/users/"+userID)
		.then().log().all()
		.assertThat()
		.statusCode(204);
		
		System.out.println("The user ID : "+userID+ " is deleted ");
	
	//4.GET(404)
	given().log().all()
	.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
	.when()
	.get("/public/v2/users/"+userID)
	.then().log().all()
	.assertThat()
	.statusCode(404)
	.and()// but should receive 404
	.body("message", equalTo("Resource not found"));

	
	
	}

}
