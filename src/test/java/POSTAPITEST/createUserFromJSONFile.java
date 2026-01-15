package POSTAPITEST;

import org.testng.annotations.BeforeMethod;
import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class createUserFromJSONFile 
{
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI="https://gorest.co.in";
	}
	
	@Test
	public void createUserFromJSONfileInput()//create Project-->sorceFolder
	{
		given().log().all()
			.header("authorization","Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
				.contentType("application/json")
				.body(new File("./src/test/resources/jsons/user.json"))
					.when()
						.post("/public/v2/users")
							.then().log().all()
								.assertThat()
									.statusCode(201);
						
		
			
	}
}
