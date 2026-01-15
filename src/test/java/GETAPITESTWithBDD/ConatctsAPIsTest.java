package GETAPITESTWithBDD;

import static io.restassured.RestAssured.*;//import will works for the varaiables and not for the method
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ConatctsAPIsTest 
{
	
	@BeforeMethod
	public void setUp() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/";
	}
	@Test(priority=1)
	public void getContactsAPI(){
		
		
		//follow the BBD -APproach
		//follow AAA formate-Arrange-Act-Assert
		
		given().log().all()
			.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTNiMzk4ZTAzZmNjNDAwMTUyZTI3MjYiLCJpYXQiOjE3NjU1MTQwNzh9.2NHj6BSy9n8hfNw75_BWsVkrOK3VpxAdnStjCN-7DHw")
				.when()
					.get("/contacts")
						.then().log().all()
							.assertThat()
								.statusCode(200)
									.and()
										.contentType(ContentType.JSON);
	}

	@Test(priority=2)
	public void getContactsAPIAuthErrorTest(){
		

		//follow the BBD -APproach
		//follow AAA formate-Arrange-Act-Assert
		
		given().log().all()
			.header("Authorization","mallu")
				.when()
					.get("/contacts")
						.then().log().all()
							.assertThat()
								.statusCode(401);
				
	}
	
	@Test(priority=3)
	public void getContactsAPIAuthInvalidTokenTest(){
		

		//follow the BBD -APproach
		//follow AAA formate-Arrange-Act-Assert
		
		String errorMessage = given().log().all()
			.header("Authorization","mani")
				.when()
					.get("/contacts")
						.then()
							.extract()
								.path("error");
		
		System.out.println("The error Message is  : "+errorMessage);
		Assert.assertEquals(errorMessage, "Please authenticate.");
		
							
	}
	
	
}
