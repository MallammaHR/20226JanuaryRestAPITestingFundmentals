package createUserWithLombok;

import org.testng.annotations.Test;

import static  io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;
public class CreateUserWithLombokTest
{
	
	public static String getRandomEmailID()
	{
		return "automation"+System.currentTimeMillis()+"@opencart.com";
	}
	
	
		@Test
	public void createuserWithLambokTest()
	{
		RestAssured.baseURI ="https://gorest.co.in";
		
		//UserLombok user = new UserLombok("mallu899",getRandomEmailID() , "female", "Acive");
		UserLombok user = new UserLombok(
			    "mallu899",
			    getRandomEmailID(),
			    "female",
			    "active"
			);
		
		
		Integer userID =given().log().all()
				.contentType(ContentType.JSON)
					.header("authorization","Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
					.body(user)
						.when()
							.post("/public/v2/users")
								.then().log().all()
									.assertThat()
										.statusCode(201)
											.extract()
											 .path("id");
											 	
			
			
			System.out.println("The user ID is : "+userID);
			
			System.out.println("--------------------------------------------------------------");
			
			given().log().all()
				.header("authorization","Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
					.when()
						.get("/public/v2/users/"+userID)
							.then().log().all()
								.assertThat()
									.statusCode(200)
										.and()
											.body("id",equalTo(userID));
		
		
		
	}

}
