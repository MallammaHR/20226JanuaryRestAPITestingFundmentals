package JaywayJSONPathConcepts;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Outh2JaywayJsonPathEvaluatorOfSpotify 
{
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

		Response response =RestAssured.given().log().all().
		header("Authorization","Bearer "+accesstoken)
		.when()
			.get("/v1/albums/4aawyAB9vmqN3uQ7FjRGTy");
		
		String responseBody  = response.getBody().asString();
	
		ReadContext ctx = com.jayway.jsonpath.JsonPath.parse(responseBody);
	
		
		String albumType = ctx.read("$.album_type");
		System.out.println("Album-type : "+albumType);
		
		Integer totalTracks =ctx.read("$.total_tracks");
		System.out.println("toital tracks : "+totalTracks);
		
		List<String> allmarkets =ctx.read("$.available_markets");
		System.out.println("Avaialable markests  : "+allmarkets);
		
		List<Object> imagesInfo = ctx.read("$.images.[?(@.height==300)].['url','width']");
		System.out.println("Images Information : "+imagesInfo);
		
		//url of all images
		String imageURLs = ctx.read("$.images[*].url");
		System.out.println("Images-Url : "+imageURLs);
		
		String trackItems = ctx.read("$.tracks.items[*].artists[*].name)");
		System.out.println("All TrackItems : "+trackItems);
	}

	
}
