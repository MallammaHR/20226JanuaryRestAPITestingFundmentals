package AuthAPITest;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Oauth2SpotifyAPITest {
	private String accesstoken;

	@BeforeMethod
	public void getAccessToken() {
		RestAssured.baseURI = "https://accounts.spotify.com";

		Response response = given().contentType(ContentType.URLENC).formParam("grant_type", "client_credentials")
				.formParam("client_id", "cac5af7c8ebb4c90ae07f9e6364f9fb2")
				.formParam("client_secret", "612f16c85cbf40cda2d5d50a45805a78").when().post("/api/token");

		Assert.assertEquals(response.getStatusCode(), 200);
		response.prettyPrint();

		JsonPath js = response.jsonPath();
		accesstoken = js.getString("access_token");
		System.out.println("The access Token is : " + accesstoken);

	}

	//if we use outh2 with header then,we need to append it with Bearer
	@Test
	public void oauthTestWithheader() {

		RestAssured.baseURI="https://api.spotify.com";

		RestAssured.given().log().all().
		header("Authorization","Bearer "+accesstoken)
		.when()
			.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy")
		.then().log().all()
			.assertThat()
		.statusCode(200);
	}
	
	
	//if we use outh2() directly then no need yo appedn it with Bearer(it will be added automatically and restassured will take care of the header)
	@Test
	public void oauthTestwithoauthMethod()
	{
		RestAssured.baseURI="https://api.spotify.com";

		RestAssured.given().log().all()
		.auth()
		.oauth2(accesstoken)
	
		.when()
			.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy")
		.then().log().all()
			.assertThat()
		.statusCode(200);
	}
}
