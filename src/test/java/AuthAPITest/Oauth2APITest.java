package AuthAPITest;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Oauth2APITest 
{
	private String accessToken;
	@BeforeMethod
	public void getAccessToken()
	{
		RestAssured.baseURI = "https://test.api.amadeus.com";
		
		Response response =RestAssured.given().log().all()
				.contentType(ContentType.URLENC)
				.formParam("grant_type", "client_credentials")
				.formParam("client_id", "VXBJs37GsjZLfpjh7VqJrNdFLV0uryvV")
				.formParam("client_secret", "QO9X6yaeB1HfANf7")
					.when()
				.post("/v1/security/oauth2/token");
		
		Assert.assertEquals(response.getStatusCode(), 200);
		response.prettyPrint();
		JsonPath js=response.jsonPath();
		String access_token=js.getString("access_token");
		System.out.println("The access Token is : "+access_token);
	}
	
	@Test
	public void test1()
	{
		
	}
}
