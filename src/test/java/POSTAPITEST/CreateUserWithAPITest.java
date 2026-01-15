package POSTAPITEST;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
import java.nio.file.Paths;
import  static org.hamcrest.Matchers.*;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateUserWithAPITest 
{
	public String getRandomeEmailId()
	{
		return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
	}
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI="https://gorest.co.in";
	}
	
	//co-reltaion:which means the relation between the two API's
	
	@Test
	public void createUserFromJSONfileInput() throws IOException//create Project-->sorceFolder
	{
		String emailId = getRandomeEmailId();
		//convert the JSON file Content to String 
		String rawJson = new String(Files.readAllBytes(Paths.get("./src/test/resources/jsons/user.json")));
		String updatedJSON=rawJson.replace("{{email}}", emailId);
		Integer userID=given().log().all()
			.header("authorization","Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
				.contentType("application/json")
				.body(updatedJSON)
					.when()
						.post("/public/v2/users")
							.then().log().all()
								.assertThat()
									.statusCode(201)
										.extract()
											.path("id");
		
		System.out.println("The user ID is : "+userID);
		
		System.out.println("---------------------------------------------------------------------------------");
		
		given().log().all()
		.header("authorization","Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
			.contentType("application/json")
				.when()
					.get("/public/v2/users/"+userID)
						.then().log().all()
							.assertThat()
								.statusCode(200)
									.and()
										.body("id", equalTo(userID));
										
	}
	
}
